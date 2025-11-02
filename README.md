# MethodDumper

A JetBrains IntelliJ IDEA plugin for extracting Java method signatures and bodies from project source files into structured JSON format.

## Overview

MethodDumper automates the process of scanning Java source files within an IntelliJ IDEA project and exports all method implementations to a JSON file. The plugin provides both automatic extraction on project startup and manual extraction through a menu action.

## Features

- Automatic method extraction on project startup
- Manual method extraction via Tools menu action
- Normalized method body output with consistent formatting
- Configurable output location for manual exports
- Support for all Java files within project scope
- Thread-safe PSI traversal with read actions

## Requirements

- IntelliJ IDEA 2025.1.4.1 or later
- JDK 21 or later
- Java plugin enabled in IntelliJ IDEA

## Installation

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Run the Gradle task `buildPlugin`
4. Install the generated plugin from `build/distributions/`

Alternatively, build and run directly:
```
./gradlew runIde
```

## Usage

### Automatic Extraction

When a project is opened, MethodDumper automatically scans all Java files and exports methods to `methods.json` in the project root directory.

### Manual Extraction

Navigate to `Tools > Dump Java Methods to JSON` in the IDE menu. Select a destination directory when prompted. The plugin will generate `methods.json` in the chosen location.

## Output Format

The generated JSON file contains an array of method objects:

```json
[
  {
    "name": "methodName",
    "body": "normalized method body content"
  }
]
```

Method bodies are normalized to:
- Remove outer braces
- Eliminate excessive blank lines
- Standardize indentation
- Strip trailing whitespace

## Architecture

The plugin is organized into distinct layers:

- `core`: Method extraction logic with PSI traversal
- `model`: Data transfer objects for method representation
- `processing`: Method body normalization utilities
- `io`: JSON serialization and file writing
- `services`: High-level orchestration of extraction workflow
- `actions`: IDE action handlers for user-triggered operations
- `utils`: Project file system utilities

## Development

### Building

```
./gradlew build
```

### Testing

```
./gradlew test
```

The project includes unit tests for core functionality including method extraction, normalization, and JSON serialization.

### Technology Stack

- Kotlin 2.1.0
- IntelliJ Platform SDK 2025.1.4.1
- Gradle 8.x
- JUnit 5 for testing
- Gson for JSON serialization