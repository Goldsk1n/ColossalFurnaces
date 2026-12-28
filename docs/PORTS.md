# Colossal Furnaces: one tree, ten targets

Colossal Furnaces builds every loader and Minecraft version from this one source tree with
[Stonecutter](https://stonecutter.kikugie.dev/) 0.10, laid out as Enchanting Table Styles is. The
three earlier ports (`forge-1.20.1`, `neoforge-1.21.1`, `neoforge-26.1` branches) were merged in on Dec 2, 2026; those
branches are unchanged.

## Targets

| Node | Minecraft (declared) | Loader (declared) | Also needs | Built against | Java | Game tests |
| --- | --- | --- | --- | --- | --- | --- |
| `1.20.1-forge` | `[1.20.1,1.20.2)` | Forge `[47.4.0,48)` | | Forge 47.4.10 | 17 | 154 |
| `1.21.1-neoforge` | `[1.21.1,1.21.2)` | NeoForge `[21.1.249,21.2)` | | NeoForge 21.1.249 | 21 | 155 |
| `1.21.1-fabric` | `1.21.1` | Fabric Loader `>=0.15.11` | Fabric API `>=0.102.0+1.21.1` | Fabric API 0.102.0 (runs dev on 0.116.18, Loader 0.19.5) | 21 | 155 |
| `26.1-neoforge` | `[26.1],[26.1.1],[26.1.2]` | NeoForge `[26.1.0.19-beta],[26.1.1.15-beta],[26.1.2.71,26.1.3)` | | NeoForge 26.1.2.104 | 25 | 156 |
| `26.2-neoforge` | `[26.2,26.3)` | NeoForge `[26.2.0.57,)` | | NeoForge 26.2.0.95 | 25 | 156 |
| `26.2-fabric` | `~26.2` | Fabric Loader `>=0.19.3` | Fabric API `>=0.152.1+26.2` | Fabric API 0.152.1 (runs dev on 0.161.0, Loader 0.20.1) | 25 | 156 |
| `26.3-neoforge` | `[26.3,26.4)` | NeoForge `[26.3.0.76,)` | | NeoForge 26.3.0.118 | 25 | 156 |
| `26.3-fabric` | `~26.3` | Fabric Loader `>=0.19.3` | Fabric API `>=0.161.0+26.3` | Fabric API 0.161.0 (runs dev on 0.167.0, Loader 0.20.1) | 25 | 156 |
| `26.4-neoforge` | `[26.4,26.5)` | NeoForge `[26.4.0.34-beta,)` | | NeoForge 26.4.1.7-beta | 25 | 156 |
| `26.4-fabric` | `~26.4` | Fabric Loader `>=0.20.0` | Fabric API `>=0.169.4+26.4` | Fabric API 0.169.4 (runs dev on 26.4.1, 0.170.1, Loader 0.20.1) | 25 | 156 |

The 26.x floors are each version's first stable NeoForge build, except on 26.4, which had only betas on Dec 28, 2026; the Fabric floors are the ones Enchanting Table Styles
settled on (Fabric API 0.160 and older crash on the released 26.3), and on 26.4 Fabric API's own Loader minimum. The two
26.4 JARs cover 26.4 and 26.4.1. Fabric nodes compile against their floors, so a
call that is newer fails the build; `-Pfabric_floor=true` runs dev on them. NeoForge and Forge nodes compile and run on
one version: check their floors by running on them before a release.

## What had to change

### Merging the three ports (no behaviour change)

- The 1.21.1 NeoForge sources are the tree's own (`vcsVersion`); Forge 1.20.1 and NeoForge 26.1 differences are
  Stonecutter comments (`//? if forge {`, `//? if >=26 {`). 26.x's `Identifier` is a build-time rename of
  `ResourceLocation`.
- Recipes and `pack.mcmeta` differ per era: `src/variants/{1.20,1.21,26}/resources`. Forge 1.20.1 renames the data
  folders to their plural names at build; 26.x adds its item model definitions.
- ForgeGradle 6 became ModDevGradle's legacy Forge plugin. Comparison mods (JEI, The One Probe, Colossal Chests, Iron
  Furnaces) load in dev runs only with `-Pdev_tools=true`.
- Proof: each node's JAR matched its released 1.0.0 JAR entry for entry (classes by bytecode without line tables,
  resources by content), and game tests passed with the old counts (151, 152, 153). The menu fix of 1.1.0 added
  one test per family (154, 155, 156).

### NeoForge 26.2 and 26.3

- NeoForge removed its slot item handlers (`IItemHandler`, `ItemStackHandler`, `ItemHandlerHelper`) after 26.1. The
  mod's stand-ins of the same shape (`platform/items`, written for this mod, saving the same `Items`/`Size` layout) take
  their place; the build maps the imports. The 26.1 transfer adapter (`util/LegacyItemHandlerAdapter`) sits on top.
- 26.2 and 26.3: the screen is `minecraft.gui.screen()`, light lookups are `LightCoordsUtil.getLightCoords`, render
  pipelines take a bind group layout and colour target state instead of a sampler name.
- 26.3 only: render pipelines moved to `com.mojang.renderpearl`; blocks have no codecs; config type `COMMON` became
  `LOCAL` (file `colossalfurnaces-local.toml`); NeoForge's fuel event is gone.
- 26.3 fuel: fuel is an item component (`cooking_fuel`) whose burn time and cooking speed depend on the block burning
  it. Vanilla's smoker and blast furnace still burn a fuel for half as long as a furnace, as on every version; their 2x
  speed moved from the recipes (200 ticks now, not 100) to the fuel's speed in those blocks, so vanilla gets the same
  items per fuel as before. `util/CookingFuels` keeps 1.0's rules: every Core gets a fuel's full furnace burn time, and
  each Core cooks at its vanilla machine's speed, so Colossal Smokers and Blast Furnaces stay 2x as fast and, as since
  1.0, get twice a vanilla smoker's items per fuel. Datapack changes to fuels apply. The modded-fuel game test uses an item carrying the component.
- NeoForge 26.2+ warns at every launch about `logoFile`: those JARs use `iconFile` (the logo is square).

### 26.4 (NeoForge and Fabric)

- Moved or renamed classes (`RenderPipelines`, `SoundType` to `BlockSoundSets`, `HolderLookup.Provider` to
  `HolderGetter.Provider`, `Mth.clamp` to `Math.clamp`, the GUI's `GuiPipeline.TEXTURED`) are build-time renames in both
  build scripts.
- Screens, block entity renderers and particle providers live in client registries, named as their menu, block entity or
  particle type. NeoForge fills them from `RegisterEvent`; Fabric registers screens and renderers directly.
- Every menu slot names its section (input, fuel, result, inventory, hotbar), used by keyboard navigation and the
  narrator: `PagedItemHandlerSlot.Role`.
- NeoForge menus send their extra data through `writeClientSideData` on the menu provider, and its GUI event became
  `RenderHudEvent`.
- Vanilla dropped the shared entity pipeline snippet, so the formed body's pipeline spells out what it took from it.

### Fabric 26.3, 26.2 and 1.21.1

- `fabric/`: the entry points (registries in order, config, Fabric Transfer API storage, client screens, renderers,
  particles, the Interface hint), menus that carry their machine's position (`FabricMenus`), the transfer adapter
  (`HandlerStorage`, transactional over the slot handlers) and the Interface's neighbour access (`FabricItems`).
- `platform/registries` and `platform/config`: stand-ins for NeoForge's `DeferredRegister` (registers at once) and
  `ModConfigSpec` (a small TOML file with the same keys and defaults), so the registry and config classes read the same
  on every loader.
- The vanilla flame particle's constructor is opened by an access widener (1.21.1) or class tweaker (26.x), as
  NeoForge's access transformer opens it.
- Fabric 1.21.1 has no unlit entity shader: the formed body uses vanilla's cutout entity type, and its vertices carry
  an upward normal so the shader adds no shading of its own; the face shading stays in the vertex colour, as on
  NeoForge. The formed body renders off-screen (vanilla's hook) instead of NeoForge's render bounding box.
- Fuel: Fabric's `FuelRegistry` on 1.21.1, vanilla fuel values on 26.2, the 26.3 component rules on 26.3.
- Game tests: 1.21.1 uses Fabric's `fabric-gametest` entry point with the generator. Fabric 26.x only finds annotated
  methods, so in game test runs (`-Dfabric-api.gametest`) the entry point registers the generated test functions and a
  mixin (`fabric/mixin/MappedRegistryMixin`, 26.x only) adds the tests when their registry freezes. The tests' item
  access runs over Fabric's transfer API through NeoForge-shaped stand-ins (`fabric/gametest`), so the same test
  bodies check what hoppers and other mods see. The modded-fuel test registers its fuel through Fabric's fuel API.

## Layout

- `settings.gradle.kts`: the nodes; `stonecutter.gradle.kts`: the active node and the `fabric`/`neoforge`/`forge`
  constants; `versions/<node>/gradle.properties`: each node's versions, ranges, Java and resource era.
- `build.neoforge.gradle.kts` (ModDevGradle), `build.forge.gradle.kts` (legacy Forge), `build.fabric.gradle.kts` (Loom
  through loom-back-compat). Each leaves the other loaders' packages and files out.
- Every game test run starts from a fresh world (`run-gametest/`): items dropped by an earlier run were counted by the
  drop tests and failed them.
- Dev servers use port 25570 so they can run beside other projects' servers.

## Checks run (Dec 2-4, 2026; 26.4 on Dec 28)

For every node: build, the full game test suite (on a fresh world), a dedicated server boot to `Done`, and a dev client
playing the in-game checklist (forming, menus from every part, GUI clicks, cooking, Interfaces and hoppers, XP, mining
the Core, chunk unloads, the comparator, a save and restart, two config edits). Two players on a dedicated server, and
its restart, on NeoForge and Fabric for 26.3 and 26.4.1. Both 26.4 nodes were also played on plain
26.4 with the oldest loaders; JARs built against 26.4 and 26.4.1 hold the same classes and resources. Floors: the full game test suite also passed on Forge 47.4.0 (and the
client checklist; `-Pdeps.forge=47.4.0 "-Pdeps.forge_range=[47.4.0,48)"`), NeoForge 26.2.0.57, 26.3.0.76 and
26.4.0.34-beta (`-Pdeps.neoforge=<version>`) and on each Fabric node's Loader and Fabric API floors (`-Pfabric_floor=true`).

Beside other mods: on 26.3 (NeoForge and Fabric) with Sodium, Iris, Lithium, Entity Culling, MoreCulling, Better Block
Entities, ImmediatelyFast, ModernFix, C2ME, ScalableLux, AsyncParticles and Mouse Tweaks, at the versions popular
modpacks pin. Under an Iris shader pack (Complementary Reimagined) on NeoForge 26.4.1, Fabric 26.4.1, Fabric 26.3, Fabric 26.2
and NeoForge 1.21.1.
