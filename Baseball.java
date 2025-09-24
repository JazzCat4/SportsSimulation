package edu.iastate.cs2280.hw1;

/**
 * @author Ethen Santana
 * Sports Household class with a preference in Baseball
 */
public class Baseball extends SportsHouseholds {

	public Baseball(NeighborhoodGrid grid, int row, int column, int interestLevel) {
		super(grid, row, column, interestLevel);
	}

	@Override
	public Sports getPreference() {
		return Sports.BASEBALL;
	}

	@Override
	public Household next(NeighborhoodGrid newGrid, int month) {

		int[] preferences = new int[7];
		// Survey the surrounding households, counting preferences
		survey(preferences);
		
		Household h;
		int newInterestLevel;
		// Behaviors according to rules
		// 1. If its interest level reaches max, changes to nothing household
		if (interestLevel == MAX_INTEREST) {
			h = new Nothing(newGrid, row, column);
		}
		// 2. If there are more than 3 neighboring soccer households, change to a soccer household with interest level 0
		else if (preferences[6] > 3) {
			newInterestLevel = 0;
			h = new Soccer(newGrid, row, column, newInterestLevel);
		}
		// 3. If there are fewer than 2 neighboring baseball households, change to a rugby household with interest level 0
		else if (preferences[0] < 2) {
			newInterestLevel = 0;
			h = new Rugby(newGrid, row, column, newInterestLevel);
		}
		// 4. If the combined number of baseball and soccer households is greater than 5, change to nothing household
		else if (preferences[0] + preferences[6] > 5) {
			h = new Nothing(newGrid, row, column);
		}
		// 5. If the number of neighboring football households is more than twice the number of neighboring baseball houses, change to a football household with interest 0
		else if (preferences[3] > 2 * preferences[0]) {
			newInterestLevel = 0;
			h = new Football(newGrid, row, column, newInterestLevel);
		}
		// If none of these conditions are met, make duplicate household with increased interest level
		else {
			h = new Baseball(newGrid, row, column, interestLevel + 1);
		}
		
		// Return updated household
		return h;
	}
	
	@Override
	public String toString() {
		return "A" + super.interestLevel + " ";
	}

}
