package edu.iastate.cs2280.hw1;
import java.util.ArrayList;
/**
 * The Household class serves as an abstract representation of a household entity
 * within a neighborhood grid. It encapsulates details about the household's
 * location, as well as its preferences regarding sports interests.
 * The class is intended to be extended by specific household types that define
 * concrete preferences and behaviors.
 *
 * @author Ethen Santana
 *
 */
public abstract class Household {
    /**
     * An array that keeps track of the number of households in the neighborhood grid
     * with a specific sports preference. Each index in the array corresponds to the ordinal
     * value of a sport in the Sports enum.
     */
    public static final int[] members = new int[Sports.values().length];
    /**
     * The maximum allowable passion or interest level for a household in a specific sports category.
     * This constant is used to determine when a household has reached its peak interest level
     * and can no longer increase its passion for a particular sport.
     */
    public static final int MAX_INTEREST = 5;
    /**
     * The grid in which the household resides.
     */
    protected NeighborhoodGrid neighborhoodGrid;
    /**
     * The row index of the household's position in the neighborhood grid.
     */
    protected int row;
    /**
     * The column index of the household's position within the neighborhood grid.
     */
    protected int column;

    /**
     * Constructs a new Household object at the specified position in the given neighborhood grid.
     *
     * @param grid   the NeighborhoodGrid instance where the household resides
     * @param row    the row index of the household's position in the grid
     * @param column the column index of the household's position in the grid
     */
    public Household(NeighborhoodGrid grid, int row, int column) {
        neighborhoodGrid = grid;
        this.row = row;
        this.column = column;
    }

    /**
     * Surveys the preferences of neighboring households within the neighborhood grid.
     * Each neighboring household's preference is counted and stored in the 'households' array,
     * where each index corresponds to a preference from the Sports enumeration.
     *
     * @param households An array to store the aggregated counts of sports preferences for neighboring households.
     */
    protected void survey(int households[]) {
    	//If size of grid is 1,return, only survey your own house, as there are no other houses to survey
    	if (neighborhoodGrid.getSize() == 1) {
    		Sports interest = this.getPreference();
    		
    		if (interest == Sports.BASEBALL) {
				households[0] += 1;
				members[0] += 1;
			}
			else if (interest == Sports.BASKETBALL) {
				households[1] += 1;
				members[1] += 1;
				
			}
			else if (interest == Sports.EVERYTHING) {
				households[2] += 1;
				members[2] += 1;
			}
			else if (interest == Sports.FOOTBALL) {
				households[3] += 1;
				members[3] += 1;
			}
			else if (interest == Sports.NOTHING) {
				households[4] += 1;
				members[4] += 1;
			}
			else if (interest == Sports.RUGBY) {
				households[5] += 1;
				members[5] += 1;
			}
			else {
				households[6] += 1;
				members[6] += 1;
			}
    		
    		return;
    	}
    	
    	//Use row and column to figure out position of house in neighborhoodGrid
    	
    	// Integer to determine index of the last row and column
    	int MAX = neighborhoodGrid.getSize() - 1;
    	
    	// Variables to place preferences in
    	Sports a, b, c, d;
    	// A, b, c, and d will always have a value, however the rest may not. Set to null so we can ignore them later.
    	Sports e = null;
    	Sports f = null;
    	Sports g = null;
    	Sports h = null;
    	Sports i = null;
    	
    	// Array list for sports preference
    	ArrayList<Sports> list = new ArrayList<>();
    	
    	
    	//SPECIAL CASES:
    	//Upper-left: 2x2
    	if ((row == 0) && (column == 0)) {
    		a = neighborhoodGrid.grid[0][0].getPreference();
    		b = neighborhoodGrid.grid[0][1].getPreference();
    		c = neighborhoodGrid.grid[1][0].getPreference();
    		d = neighborhoodGrid.grid[1][1].getPreference();
    		
    		
    	}
    	//Upper-Right: 2x2
    	else if ((row == 0) && (column == MAX)) {
    		a = neighborhoodGrid.grid[0][MAX].getPreference();
    		b = neighborhoodGrid.grid[0][MAX-1].getPreference();
    		c = neighborhoodGrid.grid[1][MAX].getPreference();
    		d = neighborhoodGrid.grid[1][MAX-1].getPreference();
    	}
    	//Bottom-Left: 2x2
    	else if ((row == MAX) && (column == 0)) {
    		a = neighborhoodGrid.grid[MAX][0].getPreference();
    		b = neighborhoodGrid.grid[MAX][1].getPreference();
    		c = neighborhoodGrid.grid[MAX-1][0].getPreference();
    		d = neighborhoodGrid.grid[MAX-1][1].getPreference();
    	}
    	//Bottom-Right: 2x2
    	else if ((row == MAX) && (column == MAX)) {
    		a = neighborhoodGrid.grid[MAX][MAX].getPreference();
    		b = neighborhoodGrid.grid[MAX][MAX-1].getPreference();
    		c = neighborhoodGrid.grid[MAX-1][MAX].getPreference();
    		d = neighborhoodGrid.grid[MAX-1][MAX-1].getPreference();
    		
    	}
    	//If col = 0: Only get houses above, below and to the right -> 3x2
    	else if (column == 0) {
    		a = neighborhoodGrid.grid[row][column].getPreference();
    		b = neighborhoodGrid.grid[row-1][column].getPreference();
    		c = neighborhoodGrid.grid[row-1][column+1].getPreference();
    		d = neighborhoodGrid.grid[row][column+1].getPreference();
    		e = neighborhoodGrid.grid[row+1][column+1].getPreference();
    		f = neighborhoodGrid.grid[row+1][column].getPreference();

    	}
    	//If col = max: Only get houses to the above, below, and to the left -> 3x2
    	else if (column == MAX) {
    		a = neighborhoodGrid.grid[row][column].getPreference();
    		b = neighborhoodGrid.grid[row-1][column].getPreference();
    		c = neighborhoodGrid.grid[row-1][column-1].getPreference();
    		d = neighborhoodGrid.grid[row][column-1].getPreference();
    		e = neighborhoodGrid.grid[row+1][column-1].getPreference();
    		f = neighborhoodGrid.grid[row+1][column].getPreference();
    		
    	}
    	//If row = 0: Only get houses to the left, right, and below -> 2x3
    	else if (row == 0) {
    		a = neighborhoodGrid.grid[row][column].getPreference();
    		b = neighborhoodGrid.grid[row][column-1].getPreference();
    		c = neighborhoodGrid.grid[row+1][column-1].getPreference();
    		d = neighborhoodGrid.grid[row+1][column].getPreference();
    		e = neighborhoodGrid.grid[row+1][column+1].getPreference();
    		f = neighborhoodGrid.grid[row][column+1].getPreference();
    		
    	}
    	//If row = max: Only get houses to the left, right, and above -> 2x3
    	else if (row == MAX) {
    		a = neighborhoodGrid.grid[row][column].getPreference();
    		b = neighborhoodGrid.grid[row][column-1].getPreference();
    		c = neighborhoodGrid.grid[row-1][column-1].getPreference();
    		d = neighborhoodGrid.grid[row-1][column].getPreference();
    		e = neighborhoodGrid.grid[row-1][column+1].getPreference();
    		f = neighborhoodGrid.grid[row][column+1].getPreference();
    		
    	}
    	// All other locations, not near the edge
    	else {
    		a = neighborhoodGrid.grid[row][column].getPreference();
    		b = neighborhoodGrid.grid[row][column-1].getPreference();
    		c = neighborhoodGrid.grid[row-1][column-1].getPreference();
    		d = neighborhoodGrid.grid[row-1][column].getPreference();
    		e = neighborhoodGrid.grid[row-1][column+1].getPreference();
    		f = neighborhoodGrid.grid[row][column+1].getPreference();
    		g = neighborhoodGrid.grid[row+1][column+1].getPreference();
    		h = neighborhoodGrid.grid[row+1][column].getPreference();
    		i = neighborhoodGrid.grid[row+1][column-1].getPreference();

    	}
    	
    	// Add all preferences to array list of preferences
    	list.add(a);
    	list.add(b);
    	list.add(c);
    	list.add(d);
    	list.add(e);
    	list.add(f);
    	list.add(g);
    	list.add(h);
    	list.add(i);
    	
    	
    	for (int index = 0; index < list.size(); index++) {
    		//Ignore if the preference is not filled (i.e. there were less preferences than 9)
    		// Increment corresponding index of households int array, and members int array
    		if (list.get(index) != null) {
    			
    			Sports interest = list.get(index);
    			if (interest == Sports.BASEBALL) {
    				households[0] += 1;
    				members[0] += 1;
    			}
    			else if (interest == Sports.BASKETBALL) {
    				households[1] += 1;
    				members[1] += 1;
    				
    			}
    			else if (interest == Sports.EVERYTHING) {
    				households[2] += 1;
    				members[2] += 1;
    			}
    			else if (interest == Sports.FOOTBALL) {
    				households[3] += 1;
    				members[3] += 1;
    			}
    			else if (interest == Sports.NOTHING) {
    				households[4] += 1;
    				members[4] += 1;
    			}
    			else if (interest == Sports.RUGBY) {
    				households[5] += 1;
    				members[5] += 1;
    			}
    			else {
    				households[6] += 1;
    				members[6] += 1;
    			}
    			
    			
    			
    		}
    	}

    	
    	
    }

    /**
     * Retrieves the sports preference of the household.
     *
     * @return The specific sport preference of the household, represented as a value from the Sports enumeration.
     */
    public abstract Sports getPreference();

    /**
     * Determines the state of the household in the next simulation step based on its current
     * context and external influences. This method computes the next household to occupy
     * the corresponding grid cell in the updated grid.
     *
     * @param newGrid the updated neighborhood grid for the upcoming simulation step
     * @param month   the current month of the simulation, potentially influencing the household's state
     * @return the household that will occupy this position in the new grid
     */
    public abstract Household next(NeighborhoodGrid newGrid, int month);

}
