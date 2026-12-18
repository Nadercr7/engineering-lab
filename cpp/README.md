![Small console tools](project-header.svg)

# Small console tools

Convert numbers between bases 2 and 16 or run the calculator. For example, enter ff, 16 and 2 in the converter to get 11111111.

[CodeAlpha projects](codealpha/) include Conway’s Game of Life, a guessing game and a task list. Each runs as a separate console program. The CI job builds all five programs on Linux with GCC.

Compile one entry point at a time. Example with GCC on Linux or macOS using `g++ -std=c++17 Simple_Calculator.cpp -o calc`, then `./calc`.

## Files

- [NumberSystemConvertor.cpp](NumberSystemConvertor.cpp)
- [Simple_Calculator.cpp](Simple_Calculator.cpp)
