package edu.iastate.cs2280.hw1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.util.Random;
import java.util.Scanner;

/**
 * NeighborhoodGrid refers to the households' layout for each simulation.
 * It is a square grid [size X size].
 *
 * @author Ethen Santana
 */
public class NeighborhoodGrid {
    /**
     * Represents the size of the neighborhood grid.
     */
    private final int size;
    /**
     * A 2D grid representing a neighborhood where each cell is occupied by a household.
     * Each of the rows and columns define the position of a household within the neighborhood.
     */
    public Household[][] grid;

    /**
     * Constructs a NeighborhoodGrid by reading household data from an input file.
     * Each square in the grid corresponds to a household defined by a specific letter
     * and (if applicable) a passion level.
     *
     * @param inputFileName the name of the file that contains the household data
     *                      used to populate the grid
     * @throws FileNotFoundException if the specified file does not exist or cannot be opened
     * @throws ParseException        if the data in the file is not in the expected format or
     *                               contains invalid household specifications
     */
    public NeighborhoodGrid(String inputFileName) throws FileNotFoundException, ParseException {
    	
    	// First, find size of grid
    	File f = new File(inputFileName);
    	Scanner Outer = new Scanner(f);
    	String line = Outer.nextLine();
    	int count = 0;
    	Scanner Inner = new Scanner(line);
    	while (Inner.hasNext()) {
    		Inner.next();
    		count += 1;
    	}
    	// Initialize grid, and size
    	size = count;
    	grid = new Household[size][size];
    	Outer.close();
    	Inner.close();
    	
    	
    	
    	Scanner s = new Scanner(f);
    	// Go through each row and column, and read from the file to get the data for the household
    	for (int row = 0; row < size; row++) {
    		for (int col = 0; col < size; col++) {
    			
    			String str = s.next();
    			Household h;
    			// Check to see if household is Nothing or Everything first
    			if (str.equals("N")) {
    				h = new Nothing(this, row, col);  				
    			}
    			else if (str.equals("E")) {
    				h = new Everything(this, row, col);
    			}
    			else {
    				// All other options have a interest level, meaning the string length is 2
    				// Subtract by char 0 as the char at index 1 of str will be in ASCII value, subtracting by the char 0 will give its numerical value
    				int interest = str.charAt(1) - '0';
    				char sport = str.charAt(0);
    				
    				// Baseball
    				if (sport == 'A') {
    					h = new Baseball(this, row, col, interest);
    				}
    				// Basketball
    				else if (sport == 'B') {
    					h = new Basketball(this, row, col, interest);
    				}
    				// Football
    				else if (sport == 'F') {
    					h = new Football(this, row, col, interest);
    				}
    				// Rugby
    				else if (sport == 'R') {
    					h = new Rugby(this, row, col, interest);
    				}
    				// Soccer
    				else {
    					h = new Soccer(this, row, col, interest);
    				}
    				
    				
    			}
    			// Add the new household object to its corresponding grid space
    			grid[row][col] = h;
    		}
    	}
    	// Close the scanner
    	s.close();
    }
    

    /**
     * Constructs a NeighborhoodGrid of a specified size.
     * If the provided size is greater than zero, it initializes an empty grid of the
     * specified dimensions. Otherwise, it throws an IllegalArgumentException.
     *
     * @param size the size of the grid (number of rows and columns). Must be greater than 0.
     * @throws IllegalArgumentException if the size is not greater than 0.
     */
    public NeighborhoodGrid(int size) {
        this.size = size;
        if (size > 0) {
            grid = new Household[size][size];
        } else {
            throw new IllegalArgumentException("Width must be > 0");
        }
    }

    /**
     * Retrieves the size of the neighborhood grid.
     *
     * @return the size of the grid, representing the number of rows and columns.
     */
    public int getSize() {
        return size;
    }


    /**
     * Randomly initializes the grid of the NeighborhoodGrid instance with various household types.
     * Each cell in the grid is assigned one of the household types (Basketball, Football, Baseball,
     * Soccer, Everything, Nothing, or Rugby) based on a random selection.
     */
    public void randomInit() {
    	Random r = new Random();
    	// Iterate through each row and column to add a randomly created household to each
    	for (int row = 0; row < grid.length; row++) {
    		for (int col = 0; col < grid[0].length; col++) {
    			// Get random int i to randomly decide type of household
    			int i = r.nextInt(7);
    			
    			// Depending on int, create new household h
    			
    			Household h;
    			// Everything
    			if (i == 2) {
    				h = new Everything(this, row, col);
    			}
    			// Nothing
    			else if (i == 4) {
    				h = new Nothing(this, row, col);
    			}
    			// For Sports Households
    			else {
    				// Get random interest level for household
    				int interest = r.nextInt(6);
    				// Baseball
    				if (i == 0) {
    					h = new Baseball(this, row, col, interest);
    				}
    				// Basketball
    				else if (i == 1) {
    					h = new Basketball(this, row, col, interest);
    				}
    				// Football
    				else if (i == 3) {
    					h = new Football(this, row, col, interest);
    				}
    				// Rugby
    				else if (i == 5) {
    					h = new Rugby(this, row, col, interest);
    				}
    				// Soccer
    				else {
    					h = new Soccer(this, row, col, interest);
    				}
    			}
    			
    			// Add household to grid
    			grid[row][col] = h;
    		}
    	}
    	
    }

    /**
     * Output the Neighborhood grid.
     * For each square, output the letter associated with the household occupying the square.
     * If the household is interested in a sport, output the interest level in that sport followed
     * by a blank space. Otherwise, output two blank spaces after the letter. One of the blank space
     * is part of toString() implementation of the households
     *
     * @return String
     */
    public String toString() {
    	// Iterate through each row and column
    	for (int row = 0; row < grid.length; ++row){
    		for (int col = 0; col < grid[0].length; ++col) {
    			// Print household in each column
    			System.out.print(grid[row][col]);
    		}
    		// Print a new line for the next row
    		System.out.println();
    	}
    	return "";
    }

    /**
     * Write the Neighborhood grid to a file.
     *
     * @param outputFileName
     * @throws FileNotFoundException
     */
    public void write(String outputFileName) throws FileNotFoundException {
    	// Set up file
    	PrintWriter writer = new PrintWriter(outputFileName);
    	
    	
    	// Iterate through each row and column
    	for (int row = 0; row < grid.length; ++row) {
    		for (int col = 0; col < grid.length; ++ col) {
    			// Print the household in row and col
    			writer.print(grid[row][col].toString());
    			// Make sure there is no extra space on the last column
    			if (col != grid.length-1) {
        			writer.print(" ");

    			}
    		}
    		// Print new line after each completed row
    		writer.println();
    	}
    	writer.close();
    }
}
