# Othello - JavaFX

Othello game application developed in Java/JavaFX as part of the ATLG3 course at HE2B ESI (2019-2020)

## Overview

This application uses the Model-View-Controller (MVC) and Observer design patterns.

- **Model**: Manages all game elements, including players, pieces, and the board.
- **View**: Built with JavaFX, consists of two main screens:
  - Home screen: contains buttons and input fields
  - Game screen: displays the board, player information, and move history
- **Controller**: Handles launching the game and user interactions.

Visual elements automatically update based on the game state, and the game controller responds when the game ends.


## Prerequisites

- Java JDK 11 or later
- JavaFX SDK corresponding to your JDK version (downloadable from [https://openjfx.io](https://openjfx.io))


## Installation

### 1. Download JavaFX

1. Go to [https://openjfx.io](https://openjfx.io) and download the SDK for your platform.
2. Extract it to a folder, e.g., `C:\javafx-sdk-20` on Windows or `/opt/javafx-sdk-20` on Linux/Mac.

### 2. Compile the project

Open a terminal in the project root directory and run:

```bash
javac --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -d build/classes -sourcepath src src/esi/atl/g43729/othello/Othello.java

```

Replace `/path/to/javafx-sdk/lib` with the actual path to the `lib` folder of your JavaFX SDK.

### 3. Run the project

After compilation, run the main class:

```bash
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -cp build/classes esi.atl.g43729.othello.Othello
```

## Usage

After building and running, follow the on-screen instructions to play Othello.

## Disclaimer
This repository was created as part of coursework. Some files (such as starter code, assignments, resources) were provided by the instructor or belong to third parties. All rights to these materials remain with their original authors and/or copyright holders.

My own contributions in this repository are shared under the MIT License. Files provided by instructors, external authors, or third parties are **not** covered by this license.

### Instructor-provided Materials

This repository does not include any materials provided by the instructor, except for the assignment itself.
