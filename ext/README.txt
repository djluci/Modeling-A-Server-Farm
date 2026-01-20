Project 2 - Grid

Files to run:
    - Compile: javac Grid.java 
    - Run: java Grid <rows> <cols> [sign]

What the program does:
    - Generates and prints a rectangular grid with the requested amount of rows and columns.
    - Prints out ragged grid 
    - Has an equality check
    - Prints a usage method when arguments are missing or invalid

Command line arguments:
    - <rows> : (positive integers REQUIRED) - number of rows in grid 
    - <cols> : (positive integers REQUIRED) - number of cols in grid
    - [sign] : (Optional) - changes the sign of elements in grid 
        - positive: 1, +, pos, and true
        - negative: 0, -, neg, and false
    
Output: 
    - Rectangular grid with random integers in the chosen sign range
    - Ragged grid w/ lengths of the row being 1, 2, and 3
    - Prints out the equality check 3 different times

Examples: 
    - java Grid 10 10 neg 
    - java Grid 3 5

Reminder:
    - If two arguments are not given then prints out:
        - Usage: java Grid <rows> <cols> [sign] and closes to try again

LIFE SIMULATION STEPS:

This driver lets you control the simulation from the command line without changing code.  
It works with the provided classes: `Landscape`, `LandscapeDisplay`, `Grid`, and `Cell`.

Compile first:
javac LifeSimulation.java

Ex.

# Default (100x100, 25% alive initially, 6px cells, continuous, 250ms pause)
java LifeSimulation

# Visualize ONLY the initial board (sanity check) and exit
java LifeSimulation 100 100 0.25 6 0 0

# Advance exactly one step then exit
java LifeSimulation 80 80 0.20 8 1 500

# Slower, larger grid for demo
java LifeSimulation 150 150 0.30 5 500 300