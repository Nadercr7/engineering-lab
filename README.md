![Engineering lab](cover.svg)

# Engineering lab

Small programs I use to explore one idea at a time. Each directory has its own setup.

| Module | Try it |
| --- | --- |
| [Android catalog](android/catalog/) | Open a phone and a TV. Both screens use the same product model and adapter with different layouts. |
| [C++](cpp/) | Convert ff from base 16 to binary, or run Conway’s Game of Life. |
| [Python](python/) | Test search and sort on duplicates, explore NumPy or try a desktop game. |
| [Problem solving](problems/) | Compare standalone programs with functions written for an online judge. |
| [Home monitor](desktop/home-monitor/) | Inspect simulated events in a desktop app. |
| [Arduino](hardware/line-follower/) | Trace how two sensor inputs steer a line follower. |

## Checks

From the repository root, run `python -m unittest discover -s python/algorithms -v`. GitHub Actions also [compiles five C++ programs](.github/workflows/cpp.yml) and [builds the Android catalog](.github/workflows/android.yml). Android unit tests cover product details, USD formatting, blank names and invalid prices.

[Big O notes](python/complexity/) · [NumPy notebook](python/numpy-notes/) · [Python basics](python/basics/)
