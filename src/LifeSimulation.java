/**
 * Author: Duilio
 * File: LifeSimulation
 * Date: September 29, 2025
 * Simulates conway's game of life utilizing LandscapeDisplay and Landscape.
 */

public class LifeSimulation {
    public static void main(String[] args) throws InterruptedException {
        // Default values
        int rows = 100;
        int cols = 100;
        double chance = 0.25;
        int scale = 6;
        int steps = Integer.MAX_VALUE;

        // initialize landscape 
        Landscape landscape = new Landscape(rows, cols, chance);

        // initialize display
        LandscapeDisplay display = new LandscapeDisplay(landscape, scale);

        // shows initial board
        display.repaint();

        // run simulation
        for(int i = 0; i < steps; i++) {
            Thread.sleep(250);
            landscape.advance();
            display.repaint();
        }
    }
}
