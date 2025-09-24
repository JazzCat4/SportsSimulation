package edu.iastate.cs2280.hw1;

import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Performs simulations over the neighborhood grid.
 *
 * @author Ethen Santana
 */
public class Neighborhood {
    /**
     * Updates the grid by calculating the next state of each household in the grid.
     * Each household in the old grid determines its new state and updates the
     * corresponding position in the new grid.
     *
     * @param oldGrid      the current state of the neighborhood grid (old grid)
     * @param newGrid      the updated state of the neighborhood grid (new grid)
     * @param currentMonth the current month of the simulation, used for household updates
     */
    public static void updateGrid(NeighborhoodGrid oldGrid, NeighborhoodGrid newGrid, int currentMonth) {
    	// Iterate through every household in oldGrid
    	
    	// 2D grid with dimensions of size x size, so iterate through each row and col
    	for (int row = 0; row < oldGrid.getSize(); row++) {
    		for (int col = 0; col < oldGrid.getSize(); col++) {
    			// Get new state of household
    			Household h = oldGrid.grid[row][col].next(newGrid, currentMonth);
    			// Place updated state of household in corresponding spot in newGrid
    			newGrid.grid[row][col] = h;
    		}
    	}
    }

    /**
     * The main method serves as the entry point for the simulation of neighborhood sports preferences.
     * It allows users to initialize grids (randomly or from a file), set the duration of the simulation,
     * and view the evolution of the grid over time.
     *
     * @param args command-line arguments passed to the application
     * @throws FileNotFoundException  if the specified file for grid input is not found
     * @throws ParseException         if there is an error in parsing the input file for the grid
     * @throws InputMismatchException if user input does not match the expected input type
     */
    public static void main(String[] args) throws FileNotFoundException, ParseException, InputMismatchException {
        System.out.println("Neighborhood Sports Preferences");
        System.out.println("===============================");
        Scanner scan = new Scanner(System.in);
        int simNum = 1;
        int answer = -1;
        int months = 0;
        int width = 0;
        NeighborhoodGrid older = new NeighborhoodGrid(1);
        
        
        while (answer != 3) {
        	// MAIN MENU
        	System.out.println("Keys: 1 (random grid); 2 (file input); 3 (exit)");
            System.out.println();
            System.out.print("Simulation Number " + simNum + ": ");
            answer = scan.nextInt();
            System.out.println();
        	
        	
        	
        	
        	
	        if (answer == 1) {
	        	// Random grid
	        	System.out.println("Random grid");
	        	System.out.print("Enter grid width: ");
	        	width = scan.nextInt();
	        	System.out.println();
	        	System.out.print("Enter the number of months: ");
	        	months = scan.nextInt();
	        	System.out.println();
	        	System.out.println();
	        	
	        	System.out.println("Initial Grid:");
	        	System.out.println();
	        	
	        	older = new NeighborhoodGrid(width);
	        	older.randomInit();
	        	System.out.println(older);
	        }
	        else if (answer == 2) {
	        	// Grid from file
	        	System.out.println("Grid input from a file");
	        	System.out.print("File name: ");
	        	String fileName = scan.next();
	        	System.out.println();
	        	System.out.print("Enter the number of months: ");
	        	months = scan.nextInt();
	        	System.out.println();
	        	System.out.println();
	        	
	        	System.out.println("Initial grid: ");
	        	System.out.println();
	        	
	        	older = new NeighborhoodGrid(fileName);
	        	System.out.println(older);
	        	
	        }
	        
	        if (answer == 1 || answer == 2) {
	        	// SIMULATION
	        	// Runs until the final month
	        	for (int currentMonth = 1; currentMonth <= months; currentMonth++) {
	        		// Create new neighborhood grid with same dimensions of the older one
	        		NeighborhoodGrid newer = new NeighborhoodGrid(older.getSize());
	        		// Populate newer girl with updated households from older grid
	        		updateGrid(older, newer, currentMonth);
	        		
	        		System.out.println("Updated grid for " + currentMonth + ":");
	        		System.out.println();
	        		System.out.println(newer);
	        		
	        		// Change n to newer for next iteration, so that way newer becomes older
	        		older = newer;
	        		
	        	}
	        	System.out.println();
	        	System.out.println("Final Grid: ");
	        	System.out.println();
	        	System.out.println(older);
	        }
	        
	        
	        else {
	        	if (answer != 3) {
	        		System.out.println("Please enter a valid input!");
	        	}
	        }
	        
	
	    }
        
        scan.close();
    }
}
