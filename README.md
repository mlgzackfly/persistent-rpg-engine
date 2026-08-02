# Persistent RPG Engine

A small Java 17 domain engine for persistent RPG plugins and games. It provides reusable rules for content identifiers, registries, weighted character paths, ordered progression, and cooldown tracking without bundling a specific setting, story, map, or content pack.

## Included APIs

- `ContentDefinition` and `ContentRegistry` for stable, validated content IDs
- `WeightedPath` for immutable pure or mixed character paths
- `ProgressionStep` and `LinearProgression` for ordered campaign stages
- `CooldownBook` for deterministic ability and event cooldowns
- A neutral sample showing how a game can define its own roles and equipment

The engine has no runtime dependencies and does not include a Paper plugin entry point. A game plugin owns presentation, persistence, world generation, and content definitions while using this module for shared domain rules.

## Build

```bash
./build.sh
```

The script compiles the engine, runs its tests, and writes `build/persistent-rpg-engine.jar`.

## Integration

Add the generated JAR to the compile classpath of a Java 17 project. Content remains in the consuming project:

```java
record Item(String id, int power) implements ContentDefinition {}

ContentRegistry<Item> items = new ContentRegistry<>();
items.register(new Item("training_blade", 4));

WeightedPath<String> path = WeightedPath.mixed("guard", "scout", 70);
```

The API rejects duplicate or malformed IDs and invalid path weights early, before content reaches runtime state.

## Repository Boundary

This repository is intentionally setting-neutral. Do not commit private content packs, source material, research notes, server data, world files, player data, or generated binaries. `tools/check-public-tree.sh` enforces the generic file-level boundary before commits and in CI.

Game-specific names, dialogue, maps, quests, assets, and balancing belong in a separate content repository. Public examples must be independently written and use neutral placeholder content.

## License

The engine source is available under the [MIT License](LICENSE). That license applies only to files in this repository and grants no rights to third-party settings or content loaded by a consuming project.
