package edu.iastate.cs2280.hw1;

/**
 * @author Ethen Santana
 * Sports household with a preference in Football
 */
public class Football extends SportsHouseholds{

	public Football(NeighborhoodGrid grid, int row, int column, int interestLevel) {
		super(grid, row, column, interestLevel);
	}

	@Override
	public Sports getPreference() {
		return Sports.FOOTBALL;
	}

	@Override
	public Household next(NeighborhoodGrid newGrid, int month) {

		int[] preferences = new int[7];
		// Survey the surrounding households, counting preferences
		survey(preferences);
		
		Household h;
		int newInterestLevel;
		// Behaviors according to rules
		
		// Special rules for months 4, 5, and 6
		if (month == 4 || month == 5 || month == 6){
			// Increase interest level if there is at least 1 Everything or Nothing household
			if (preferences[2] + preferences[4] >= 1) {
				newInterestLevel = interestLevel + 1;
			}
			// Interest level stays the same if above condition is not met
			else {
				newInterestLevel = interestLevel;
			}
				
				
			// Ensure interest does not go over max
			if (newInterestLevel > MAX_INTEREST) {
				newInterestLevel = MAX_INTEREST;
			}
			
			h = new Football(newGrid, row, column, newInterestLevel);
		}
		// All other months
		else {
				// 1. If interest level is max, change to nothing
			if (interestLevel == MAX_INTEREST) {
				h = new Nothing(newGrid, row, column);
			}
			// 2. If combined number of baseball, basketball, and football is greater than 7, change to everything household
			else if (preferences[0] + preferences[1] + preferences[3] > 7) {
				h = new Everything(newGrid, row, column);
			}
			// 3. If there are more than 3 basketball households, change to basketball with interest level 0
			else if (preferences[1] > 3) {
				newInterestLevel = 0;
				h = new Basketball(newGrid, row, column, newInterestLevel);
			}
			// 4. If there are less than 2 football households, change to baseball household with interest level 0
			else if (preferences[3] < 2) {
				newInterestLevel = 0;
				h = new Baseball(newGrid, row, column, newInterestLevel);
			}
			// Otherwise, interest level increases by 1
			else {
				h = new Football(newGrid, row, column, interestLevel+1);
			}
		
			
		}
		
		return h;
	}
	
	@Override
	public String toString() {
		return "F" + super.interestLevel + " ";
	}

}
