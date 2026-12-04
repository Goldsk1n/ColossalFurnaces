package com.colossalfurnaces.client.render;

import java.lang.reflect.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Keeps the formed body visible under Iris (and Oculus) shader packs, through Iris's public API by reflection, so the
 * build needs no Iris. Iris knows vanilla's shaders and pipelines only. On Minecraft 26.x it guessed a program for the
 * body's own pipeline whose vertex layout differs from the entity layout the body is written in (large dark red shards),
 * so the pipeline is assigned to Iris's entity programs. Before 26.x the NeoForge and Forge body uses the loader's unlit
 * entity shader, which Iris does not draw at all, so while a pack is on it takes vanilla's entity cutout instead.
 */
public final class ShaderPackPipelines {
    private static final Logger LOGGER = LoggerFactory.getLogger("colossalfurnaces");
    private static final String API = "net.irisshaders.iris.api.v0.";
    private static boolean looked;
    private static Object iris;
    private static Method packInUse;

    private ShaderPackPipelines() {
    }

    /** Assigns the pipeline to Iris's entity programs when Iris is installed; does nothing otherwise. */
    public static void assignEntityPrograms(Object pipeline) {
        Class<?> api;
        try {
            api = Class.forName(API + "IrisApi");
        } catch (ClassNotFoundException | LinkageError absent) {
            return;
        }
        try {
            Object iris = api.getMethod("getInstance").invoke(null);
            assign(api, iris, pipeline, "assignPipeline", "IrisProgram", "ENTITIES");
            assign(api, iris, pipeline, "assignPipelineShadow", "IrisShadowProgram", "SHADOW_ENTITIES");
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            LOGGER.warn("Could not tell Iris how to draw formed machines; with a shader pack on they may look wrong", e);
        }
    }

    /** Whether Iris draws the world through a shader pack right now; false without Iris. Render thread only. */
    public static boolean shaderPackInUse() {
        if (!looked) {
            looked = true;
            try {
                Class<?> api = Class.forName(API + "IrisApi");
                iris = api.getMethod("getInstance").invoke(null);
                packInUse = api.getMethod("isShaderPackInUse");
            } catch (ClassNotFoundException | LinkageError absent) {
                return false;
            } catch (ReflectiveOperationException | RuntimeException e) {
                LOGGER.warn("Could not ask Iris whether a shader pack is on; formed machines may not show under one", e);
            }
        }
        if (packInUse == null) return false;
        try {
            return (Boolean) packInUse.invoke(iris);
        } catch (ReflectiveOperationException | RuntimeException e) {
            packInUse = null;
            LOGGER.warn("Could not ask Iris whether a shader pack is on; formed machines may not show under one", e);
            return false;
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void assign(Class<?> api, Object iris, Object pipeline, String method, String programType,
            String program) throws ReflectiveOperationException {
        Class<? extends Enum> programs = (Class<? extends Enum>) Class.forName(API + programType);
        Object value = Enum.valueOf(programs, program);
        for (Method candidate : api.getMethods()) {
            Class<?>[] parameters = candidate.getParameterTypes();
            if (candidate.getName().equals(method) && parameters.length == 2 && parameters[1] == programs
                    && parameters[0].isInstance(pipeline)) {
                candidate.invoke(iris, pipeline, value);
                return;
            }
        }
        throw new NoSuchMethodException(method);
    }
}
