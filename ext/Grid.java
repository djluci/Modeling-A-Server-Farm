import java.util.Random;

/**
 * Name: Duilio Lucio
 * CS231 Grid
 * Create grids where it is possible to change the rows and cols using the terminal, as well as the change
 * the sign of the elements of the grids.
 * September 25, 2025
 */

public class Grid {
    public static void main(String[] args) {

        if(args.length < 2) {
            printUsage("Provide at least 2 arguments");
            return;
        }

        // Command line arguments
        int rows, cols;
        try {
            rows = Integer.parseInt(args[0]);
            cols = Integer.parseInt(args[1]);
        } catch(NumberFormatException e) {
            printUsage("Rows/Cols must be integers");
            return;
        }
        boolean positive = parseBoolOrDefault(args, 2, true);

        if (rows <= 0 || cols <= 0) {
            printUsage("Rows/Cols must be positive");
            return;
        }

        // Range for grid elements
        int lowerBound = positive ? 1 : -100; // positive -> [1, 101) -> 1..100
        int upperBound = positive ? 101 : 0; // negative -> [-100, 0] -> -100, -100 ... 0

        // Defines Grid
        int[][] grid = new int[rows][cols];

        // Alternative method of creating 2D Array, allocates row size and column size separately
        int[][] grid2 = new int[3][];
        for(int i = 0; i < 3; i++) {
            grid2[i] = new int[i + 1];
        }
        // Fill with randoms ints using for loops
        Random random = new Random();
        fillRandom(grid, random, lowerBound, upperBound); // values from 0-100
        fillRandom(grid2, random, lowerBound, upperBound);

        // Print grid
        System.out.println("grid (" + rows + "x" + cols +"), " + (positive ? "positive" : "negative") + " entries: ");
        printGrid(grid);
        System.out.println("\n Grid2 Ragged Cols, same sign setting: ");
        printGrid(grid2);

        // Checking if 2 matrices are equal
        int[][] arr1 = new int[2][2];
        int[][] arr2 = new int[2][2];
        int[][] arr3;
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                arr1[i][j] = i+j;
                arr2[i][j] = i+j;
            }
        } 
        arr3 = arr1;

        // Check matrices
        System.out.println("arr1 == arr2: " + (arr1 == arr2)); // False 
        System.out.println("arr1 == arr3: " + (arr1 == arr3)); // True

        // Checks for identical values
        System.out.println("gridEquals(arr1, arr2): " + gridEquals(arr1, arr2)); // true
        System.out.println("gridEquals(arr1, arr3): " + gridEquals(arr1, arr3)); // true
        System.out.println("gridEquals(arr1, grid): " + gridEquals(arr1, grid)); // false (random grid)

    }

    /**
     * Prints out the structure to use in order to run the command line arguments
     * @param why
     */
    private static void printUsage(String why) {
        if (why != null && !why.isEmpty()) {
            System.out.println("Error: " + why);
        }
        System.out.println("Usage: java Grid <rows> <cols> [sign]");
        System.out.println("<rows> <cols>: positive integers(rectangular grid size)");
        System.out.println("[sign]: true|pos|1|+ for positive, and false|neg|0|- for negative (default: positive)");
        System.out.println("Examples: java Grid 10 10 neg | java Grid 3 5");
    }

    /**
     * Creates a boolean flag that determines whether the grid should have positive or negative elements
     * @param args
     * @param index
     * @param defaultValue
     * @return
     */
    public static boolean parseBoolOrDefault(String[] args, int index, boolean defaultValue) {
        if(args.length <= index) {
            return defaultValue;
        }
        String s = args[index].trim().toLowerCase();
        if (s.equals("true") || s.equals("t") || s.equals("pos") || s.equals("+") || s.equals("1")) {
            return true;
        }
        if (s.equals("false") || s.equals("f") || s.equals("neg") || s.equals("-") || s.equals("0")) {
            return false;
        }
        return defaultValue;
    }

    /**
     * Uses a nested for loop to allocated random integers into the grid.
     * @param grid
     * @param random
     * @param lowerBound, lowest int that will appear in the grid
     * @param upperBound, highest int that will appear in the grid
     */
    private static void fillRandom(int[][] grid, Random random, int lowerBound, int upperBound) {
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                grid[i][j] = lowerBound + random.nextInt(upperBound - lowerBound);
            }
        }
    }

    /**
     * Uses a nested for loop that will print out the grid.
     * @param grid
     */
    private static void printGrid(int[][]grid) {
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                System.out.printf("%3d", grid[i][j]);
            }
            System.out.println();
        }
    }

    /**
     * Takes 2 grids and checks if both grids equal one another
     * @param arr1
     * @param arr2
     * @return true when both grids are equal to one another
     */
    public static boolean gridEquals(int[][]arr1, int[][]arr2) {
        // Both have same address or both null pointer
        if(arr1 == arr2) {
            return true;
        }
        // Either one is null
        if(arr1 == null || arr2 == null) {
            return false;
        }
        // Rows differ
        if (arr1.length != arr2.length) {
            return false;
        }
        // Compares every row in matrices
        for(int i = 0; i < arr1.length; i++) {
            // Null reference needs both arr's to be null to continue
            if(arr1[i] == null || arr2[i] == null) {
                if(arr1[i] != arr2[i]) {
                    return false;
                } else {
                    continue;
                }
            }
            // Cols are different
            if(arr1[i].length != arr2[i].length) {
                return false;
            }
            // Elements are compared
            for(int j = 0; j < arr1[i].length; j++) {
                if(arr1[i][j] != arr2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}