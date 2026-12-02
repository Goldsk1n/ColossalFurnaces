package com.colossalfurnaces.platform.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A small TOML config for loaders without one (Fabric): same builder calls as NeoForge's spec of this name, so the
 * config class reads the same on every loader; written for this mod. {@link #load(Path)} reads the file (values out of
 * range or unreadable fall back to their defaults) and writes it back with every key and its comment.
 */
public final class ModConfigSpec {
    private static final Logger LOGGER = LoggerFactory.getLogger("colossalfurnaces");
    private final List<ConfigValue<?>> values;

    private ModConfigSpec(List<ConfigValue<?>> values) {
        this.values = List.copyOf(values);
    }

    public void load(Path file) {
        Map<String, String> read = new HashMap<>();
        if (Files.exists(file)) {
            try {
                for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                    String trimmed = line.trim();
                    int eq = trimmed.indexOf('=');
                    if (trimmed.isEmpty() || trimmed.startsWith("#") || trimmed.startsWith("[") || eq < 0) {
                        continue;
                    }
                    read.put(trimmed.substring(0, eq).trim(), trimmed.substring(eq + 1).trim());
                }
            } catch (IOException e) {
                LOGGER.warn("Could not read {}, using defaults", file, e);
            }
        }
        StringBuilder out = new StringBuilder();
        for (ConfigValue<?> value : this.values) {
            value.parse(read.get(value.name));
            out.append("#").append(value.comment).append('\n');
            out.append(value.range()).append(value.name).append(" = ").append(value.value).append("\n\n");
        }
        try {
            Files.createDirectories(file.getParent());
            Files.writeString(file, out.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            LOGGER.warn("Could not write {}", file, e);
        }
    }

    public static final class Builder {
        private final List<ConfigValue<?>> values = new ArrayList<>();
        private String comment = "";

        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        public IntValue defineInRange(String name, int defaultValue, int min, int max) {
            IntValue value = new IntValue(name, this.comment, defaultValue, min, max);
            this.values.add(value);
            this.comment = "";
            return value;
        }

        public BooleanValue define(String name, boolean defaultValue) {
            BooleanValue value = new BooleanValue(name, this.comment, defaultValue);
            this.values.add(value);
            this.comment = "";
            return value;
        }

        public ModConfigSpec build() {
            return new ModConfigSpec(this.values);
        }
    }

    public abstract static class ConfigValue<T> {
        final String name;
        final String comment;
        final T defaultValue;
        T value;

        ConfigValue(String name, String comment, T defaultValue) {
            this.name = name;
            this.comment = comment;
            this.defaultValue = defaultValue;
            this.value = defaultValue;
        }

        public T get() {
            return this.value;
        }

        String range() {
            return "";
        }

        abstract void parse(String text);
    }

    public static final class IntValue extends ConfigValue<Integer> {
        private final int min;
        private final int max;

        IntValue(String name, String comment, int defaultValue, int min, int max) {
            super(name, comment, defaultValue);
            this.min = min;
            this.max = max;
        }

        @Override
        String range() {
            return "#Range: " + this.min + " ~ " + this.max + "\n";
        }

        @Override
        void parse(String text) {
            try {
                int parsed = text == null ? this.defaultValue : Integer.parseInt(text);
                this.value = parsed < this.min || parsed > this.max ? this.defaultValue : parsed;
            } catch (NumberFormatException e) {
                this.value = this.defaultValue;
            }
        }
    }

    public static final class BooleanValue extends ConfigValue<Boolean> {
        BooleanValue(String name, String comment, boolean defaultValue) {
            super(name, comment, defaultValue);
        }

        @Override
        void parse(String text) {
            this.value = "true".equalsIgnoreCase(text) ? Boolean.TRUE : "false".equalsIgnoreCase(text) ? Boolean.FALSE : this.defaultValue;
        }
    }
}
