/**
 * Author: Duilio
 * File: LifeSimulation
 * Date: September 29, 2025
 * Simulates conway's game of life utilizing LandscapeDisplay and Landscape.
 */

public class LifeSimulation {

    private static void printUsage() {
        System.out.println("Usage: java LifeSimulation [rows cols chance scale steps pause_ms]");
        System.out.println("  rows, cols   : grid size (ints)                         [100 100]");
        System.out.println("  chance       : initial alive probability in [0,1]       [0.25]");
        System.out.println("  scale        : pixel size of each cell (int)            [6]");
        System.out.println("  steps        : number of time steps to simulate (int)   [Integer.MAX_VALUE]");
        System.out.println("  pause_ms     : delay between steps in milliseconds      [250]");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java LifeSimulation");
        System.out.println("  java LifeSimulation 60 80 0.20 8 1 500");
        System.out.println("  java LifeSimulation 100 100 0.25 6 0 0   # initial board only");
    }

    public static void main(String[] args) {
        int rows = 100;
        int cols = 100;
        double chance = 0.25;
        int scale = 6;
        int steps = Integer.MAX_VALUE;

        // Parse arguments if provided
        try {
            if (args.length >= 2) {
                rows = Integer.parseInt(args[0]);
                cols = Integer.parseInt(args[1]);
            }
            if (args.length >= 3) {
                chance = Double.parseDouble(args[2]);
                if (chance < 0.0 || chance > 1.0) {
                    throw new IllegalArgumentException("chance must be in [0,1]");
                }
            }
            if (args.length >= 4) {
                scale = Integer.parseInt(args[3]);
            }
            if (args.length >= 5) {
                steps = Integer.parseInt(args[4]);
                if (steps < 0) {
                    throw new IllegalArgumentException("steps must be >= 0");
                }
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            printUsage();
            return;
        }

        // Initialize Landscape with random initial conditions
        Landscape landscape = new Landscape(rows, cols, chance);

        // Create display
        LandscapeDisplay display = new LandscapeDisplay(landscape, scale);

        // Show initial board for visual sanity-check
        display.repaint();

        // Stop after just showing the initial board if steps == 0
        if (steps == 0) {
            return;
        }

        // Main simulation loop: sleep -> advance -> repaint
        for (int i = 0; i < steps; i++) {
            try {
                Thread.sleep(250);
            } catch (InterruptedException ie) {
                // Respect interruption and exit loop gracefully
                Thread.currentThread().interrupt();
                break;
            }
            landscape.advance();
            display.repaint();
        }
    }
}