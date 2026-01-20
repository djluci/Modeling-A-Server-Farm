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