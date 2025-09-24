package edu.iastate.cs2280.hw1;

/**
 * @author Ethen Santana
 * Sports household class with a preference in Rugby
 */
public class Rugby extends SportsHouseholds{

	public Rugby(NeighborhoodGrid grid, int row, int column, int interestLevel) {
		super(grid, row, column, interestLevel);
	}

	@Override
	public Sports getPreference() {
		return Sports.RUGBY;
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
		// 2. If the combined number of football and soccer households is at least 8, change to a soccer household with interest level 2
		else if (preferences[3] + preferences[6] >= 8) {
			newInterestLevel = 2;
			h = new Soccer(newGrid, row, column, newInterestLevel);
		}
		// 3. If the number of baseball households is more than twice the number of basketball households, change to baseball household with interest level 4
		else if (preferences[0] > 2 * preferences[1]) {
			newInterestLevel = 4;
			h = new Baseball(newGrid, row, column, newInterestLevel);
		}
		// 4. If there are fewer than 2 rugby households, change to a football household with interest level 0
		else if (preferences[5] < 2) {
			newInterestLevel = 0;
			h = new Football(newGrid, row, column, newInterestLevel);
		}
		// Otherwise, increase interest level
		else {
			newInterestLevel = interestLevel + 1;
			h = new Rugby(newGrid, row, column, newInterestLevel);
		}
		
		return h;
	}
	
	@Override
	public String toString() {
		return "R" + super.interestLevel + " ";
	}

}
