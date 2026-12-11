# clear-cell-game

[![CI](https://github.com/iwang-1/clear-cell-game/actions/workflows/ci.yml/badge.svg)](https://github.com/iwang-1/clear-cell-game/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

A falling-block puzzle model in Java: click a colored cell to clear it and the same-colored cells in lines from it, and empty rows collapse.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

The `strategy` parameter sets how many neighbouring directions are searched. The game ends when a cell reaches the bottom row. A Swing front end is in `src/gui`; `test/Main.java` checks the model headlessly (scoring, row fill, game over).
