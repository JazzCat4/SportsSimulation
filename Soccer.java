package edu.iastate.cs2280.hw1;

/**
 * @author Ethen Santana
 * Sports household with a preference in Soccer
 */
public class Soccer extends SportsHouseholds{

	public Soccer(NeighborhoodGrid grid, int row, int column, int interestLevel) {
		super(grid, row, column, interestLevel);
	}

	@Override
	public Sports getPreference() {
		return Sports.SOCCER;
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
		// 2. If the combined number of football and basketball households is greater than or equal to the number of soccer households, change to everything household
		else if (preferences[3] + preferences[1] >= preferences[6]) {
			h = new Everything(newGrid, row, column);
		}
		// 3. If the number of soccer households is greater than the combined number of baseball, basketball, football, and rugby households, change to a soccer household with interest level 5
		else if (preferences[6] > preferences[0] + preferences[1] + preferences[3] + preferences[5]) {
			newInterestLevel = 5;
			h = new Soccer(newGrid, row, column, newInterestLevel);
		}
		// 4. If there are more than 4 Rugby households, change to a rugby household with interest level 3
		else if (preferences[5] > 4) {
			newInterestLevel = 3;
			h = new Rugby(newGrid, row, column, newInterestLevel);
		}
		// 5. If there are no everything households, change to nothing household
		else if (preferences[2] == 0) {
			h = new Nothing(newGrid, row, column);
		}
		// Otherwise, increase interest level
		else {
			newInterestLevel = interestLevel + 1;
			h = new Soccer(newGrid, row, column, newInterestLevel);
		}
		
		return h;
	}
	
	@Override
	public String toString() {
		return "S" + super.interestLevel + " ";
	}

}
