# Siegebreak API

Public API for building addons against the [Siegebreak](https://arrowtan.cc)
plugin, a two-team castle siege gamemode for Spigot/Paper 1.16+.

This repository holds the API only (interfaces and events). The runtime plugin
registers the implementation and ships these classes, so addons compile against
this artifact with `provided` scope and never shade it.

## Install (JitPack)

Add the JitPack repository and the dependency to your build.

### Maven

```xml
<repositories>
  <repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
  </repository>
</repositories>

<dependencies>
  <dependency>
    <groupId>com.github.GreenArrowlol</groupId>
    <artifactId>siegebreak-api</artifactId>
    <version>1.0.0-6</version>
    <scope>provided</scope>
  </dependency>
</dependencies>
```

### Gradle

```gradle
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.GreenArrowlol:siegebreak-api:1.0.0-6'
}
```

Then declare Siegebreak as a dependency in your `plugin.yml`:

```yaml
depend: [Siegebreak]      # or softdepend if optional
```

## Quick start

```java
import cc.arrowtan.siegebreak.api.SiegebreakAPI;
import cc.arrowtan.siegebreak.api.game.IGame;
import cc.arrowtan.siegebreak.api.stats.IStatsAPI;

SiegebreakAPI api = SiegebreakAPI.get();   // null if Siegebreak isn't loaded yet
if (api == null) return;

IGame game = api.getGame(player);          // null if the player isn't in a game
IStatsAPI stats = api.getStats();
```

All events live in `cc.arrowtan.siegebreak.api.events`. Register a normal Bukkit
listener to react to joins, kills, King deaths, game ends and arena toggles.

## Documentation

Full guide: https://greenarrowlol.github.io/Siegebreak/docs/developer-api

## Support

Questions and help: https://discord.arrowtan.cc
