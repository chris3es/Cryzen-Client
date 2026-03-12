# Cryzen-Client

A custom EaglercraftX 1.8 client built from scratch with advanced features, custom launcher UI, modified client mechanics, and integrated mods.

## Features

- **Custom Launcher UI**: Modern, sleek launcher interface with custom branding
- **Modified Client Features**: Enhanced gameplay mechanics and optimizations
- **Custom Branding & Theme**: Unique Cryzen visual identity throughout
- **Integrated Mods**: Pre-integrated quality-of-life mods
- **Performance Optimizations**: Optimized for smooth gameplay
- **Custom Servers**: Built-in server list with curated servers

## Project Structure

```
Cryzen-Client/
├── src/
│   ├── launcher/          # Custom launcher UI components
│   ├── client/            # Core client code
│   ├── mods/              # Integrated mods
│   ├── utils/             # Utility functions
│   ├── assets/            # Textures, sounds, etc.
│   └── theme/             # Cryzen branding and theming
├── build/                 # Build output
├── docs/                  # Documentation
├── gradle/                # Gradle wrapper
├── build.gradle           # Gradle build configuration
├── settings.gradle        # Gradle settings
└── README.md              # This file

## Installation

### Requirements
- Java 8 or higher
- Gradle 7.0+
- Git

### Build Instructions

1. Clone the repository:
```bash
git clone https://github.com/chris3es/Cryzen-Client.git
cd Cryzen-Client
```

2. Build the project:
```bash
./gradlew build
```

3. Run the launcher:
```bash
./gradlew run
```

## Development

### Setting up your development environment

1. Install IntelliJ IDEA or Eclipse
2. Clone the repository
3. Run setup:
```bash
./gradlew setupDecompWorkspace
./gradlew idea
```

### Project Modules

- **Launcher Module**: Handles UI and game launching
- **Client Module**: Core game modifications and features
- **Mods Module**: Integrated mod system
- **Assets Module**: Game resources and branding

## Integrated Mods

- Cryzen HUD
- Enhanced Chat
- Performance Optimizer
- Custom Particles
- Advanced Settings Panel

## Configuration

Edit `cryzen-config.json` to customize:
- Launcher appearance
- Server list
- Mod settings
- Client features
- Keybindings

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Credits

- EaglercraftX base
- Cryzen-Client development team

## Support

For issues, feature requests, or support, please open an issue on GitHub.

---

**Version**: 1.0.0-alpha  
**Last Updated**: 2026-03-12