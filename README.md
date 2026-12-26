# clear-cell-game

[![CI](https://github.com/iwang-1/clear-cell-game/actions/workflows/ci.yml/badge.svg)](https://github.com/iwang-1/clear-cell-game/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

A falling-block puzzle model in Java: click a colored cell to clear it and the same-colored cells in lines from it, and empty rows collapse.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

The `strategy` parameter sets how many neighbouring directions are searched. Each cleared cell scores a point. Each animation step pushes the board down and adds a random row at the top, and the game ends when a cell reaches the bottom row. `test/Main.java` checks the model headlessly (scoring, row fill, game over).

A Swing front end is in `src/gui`. It asks for the number of rows, columns and the step interval in milliseconds, and shows the score when the game ends. After building, start it with:

```bash
java -cp out gui.GameGUI
```
