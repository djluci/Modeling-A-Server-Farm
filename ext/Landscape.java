import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

/**
 * Author: Duilio Lucio
 * File: Landscape
 * Date: September 28, 2026
 * Has field to hold the array of Cell object references
 */

public class Landscape {

    /**
     * The underlying grid of Cells for Conway's Game
     */
    private Cell[][] landscape;

    /**
     * The original probability each individual Cell is alive
     */
    private double initialChance;

    /**
     * Constructs a Landscape of the specified number of rows and columns.
     * All Cells are initially dead.
     * 
     * @param rows    the number of rows in the Landscape
     * @param columns the number of columns in the Landscape
     */
    public Landscape(int rows, int columns) {
        landscape = new Cell[rows][columns];
        initialChance = 0;
        reset();
    }

    /**
     * Constructs a Landscape of the specified number of rows and columns.
     * Each Cell is initially alive with probability specified by chance.
     * 
     * @param rows    the number of rows in the Landscape
     * @param columns the number of columns in the Landscape
     * @param chance  the probability each individual Cell is initially alive
     */
    public Landscape(int rows, int columns, double chance) {
        this(rows, columns);
        initialChance = chance;
        reset();
    }

    /**
     * Recreates the Landscape according to the specifications given
     * in its initial construction.
     */
    public void reset() {
        for (int i = 0; i < getRows(); i++) {
            for (int j = 0; j < getCols(); j++) {
                boolean alive = Math.random() < initialChance;
                landscape[i][j] = new Cell(alive);
            }
        }
    }

    /**
     * Returns the number of rows in the Landscape.
     * 
     * @return the number of rows in the Landscape
     */
    public int getRows() {
        return landscape.length;
    }

    /**
     * Returns the number of columns in the Landscape.
     * 
     * @return the number of columns in the Landscape
     */
    public int getCols() {
        return landscape[0].length;
    }

    /**
     * Returns the Cell specified the given row and column.
     * 
     * @param row the row of the desired Cell
     * @param col the column of the desired Cell
     * @return the Cell specified the given row and column
     */
    public Cell getCell(int row, int col) {
        return landscape[row][col];
    }

    /**
     * Returns a String representation of the Landscape.
     */
    public String toString() {
        String value = "";
        for (int i = 0; i < getRows(); i++) {
            for(int j = 0; j < getCols(); j++) {
                value += landscape[i][j] + " ";
            }
            value += "\n";
        }
        return value;
    }

    /**
     * Returns an ArrayList of the neighboring Cells to the specified location.
     * 
     * @param row the row of the specified Cell
     * @param col the column of the specified Cell
     * @return an ArrayList of the neighboring Cells to the specified location
     */
    public ArrayList<Cell> getNeighbors(int row, int col) {
        boolean getTop = true;
        boolean getBottom = true;
        boolean getRight = true;
        boolean getLeft = true;
        if(row == getRows() - 1) { // row of specified cell
            getRight = false;
        }
        else if(row == 0) {
            getLeft = false;
        }
        if(col == getCols() - 1) { // col of specified cell
            getBottom = false;
        }
        else if(col == 0) {
            getTop = false;
        }
        ArrayList<Cell> neighbors = new ArrayList<Cell>();
        if(getRight) {
            neighbors.add(landscape[row + 1][col]);
        }
        if (getLeft) {
            neighbors.add(landscape[row - 1][col]);
        }
        if (getTop) {
            neighbors.add(landscape[row][col - 1]);
        }
        if (getBottom) {
            neighbors.add(landscape[row][col + 1]);
        }
        if (getRight && getTop) {
            neighbors.add(landscape[row + 1][col - 1]); // Top Right Cell
        }
        if (getRight && getBottom) {
            neighbors.add(landscape[row + 1][col + 1]); // Bottom Right Cell
        }
        if (getLeft && getTop) {
            neighbors.add(landscape[row - 1][col - 1]); // Top Left Cell
        }
        if (getLeft && getBottom) {
            neighbors.add(landscape[row - 1][col + 1]); // Bottom Left Cell
        }
        return neighbors; // Returns ArrayList of neighboring cells to specified location
    }

    /**
     * Advances the current Landscape by one step. 
     */
    public void advance() {
        Cell[][] newLandscape = new Cell[getRows()][getCols()];
        int aliveCells = 0;
        for(int i = 0; i < getRows(); i++) {
            for(int j = 0; j < getCols(); j++) {
                newLandscape[i][j] = new Cell(landscape[i][j].getAlive());
                newLandscape[i][j].updateState(getNeighbors(i, j));
                if (newLandscape[i][j].getAlive()) {
                    aliveCells++;
                }
            }
        }
        landscape = newLandscape;
        System.out.println("Alive Cells: " + aliveCells);
    }

    /**
     * Draws the Cell to the given Graphics object at the specified scale.
     * An alive Cell is drawn with a black color; a dead Cell is drawn gray.
     * 
     * @param g     the Graphics object on which to draw
     * @param scale the scale of the representation of this Cell
     */
    public void draw(Graphics g, int scale) {
        for (int x = 0; x < getRows(); x++) {
            for (int y = 0; y < getCols(); y++) {
                g.setColor(getCell(x, y).getAlive() ? Color.BLACK : Color.gray);
                g.fillOval(x * scale, y * scale, scale, scale);
            }
        }
    }

    public static void main(String[] args) {
    }
}