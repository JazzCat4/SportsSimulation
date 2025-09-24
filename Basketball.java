package edu.iastate.cs2280.hw1;

/**
 * @author Ethen Santana
 * Sports household class with a preference in Basketball
 */
public class Basketball extends SportsHouseholds{

	public Basketball(NeighborhoodGrid grid, int row, int column, int interestLevel) {
		super(grid, row, column, interestLevel);
	}

	@Override
	public Sports getPreference() {
		return Sports.BASKETBALL;
	}

	@Override
	public Household next(NeighborhoodGrid newGrid, int month) {

		int[] preferences = new int[7];
		// Survey the surrounding households, counting preferences
		survey(preferences);
		
		Household h;
		int newInterestLevel;
		// Behaviors according to rules
		// 1. If interest level is max, change to nothing
		if (interestLevel == MAX_INTEREST) {
			h = new Nothing(newGrid, row, column);
		}
		// 2. If there are more than 5 football households, change to football household with interest level of 2
		else if (preferences[3] > 5) {
			newInterestLevel = 2;
			h = new Football(newGrid, row, column, newInterestLevel);
		}
		// 3. If there are at least 2 neighboring soccer households, change to soccer household with interest level of 0
		else if (preferences[6] >= 2) {
			newInterestLevel = 0;
			h = new Soccer(newGrid, row, column, newInterestLevel);
		}
		// 4. If there are fewer than 2 Basketball households, change to everything
		else if (preferences[1] < 2) {
			h = new Everything(newGrid, row, column);
		}
		// 5. If the combined number of neighboring baseball, basketball, and football is greater than 6, change to everything
		else if (preferences[0] + preferences[1] + preferences[3] > 6) {
			h = new Everything(newGrid, row, column);
		}
		// Increase interest level if no rule is met
		else {
			h = new Basketball(newGrid, row, column, interestLevel+1);
		}
		
		return h;
	}
	
	@Override
	public String toString() {
		return "B" + super.interestLevel + " ";
	}

}
