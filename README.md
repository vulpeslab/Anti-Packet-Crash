# Anti Packet Crash

A client-side Fabric mod for Minecraft 1.21.11 that prevents the `Too many packets in a bundle` crash caused by misbehaving servers.

## What it does

The mod intercepts `PacketBundlePacker` and silently drops oversized packet bundles (those exceeding 4096 packets) instead of disconnecting the client with an `IllegalStateException`.

## Requirements

- Minecraft 1.21.11
- Fabric Loader 0.18.0+
- Java 21+

## Building

```bash
./gradlew build
```

The compiled jar will be placed in `build/libs/`.

## License

GNU General Public License v3.0 — see [LICENSE](LICENSE) for details.
