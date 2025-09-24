package edu.iastate.cs2280.hw1;

/**
 * @author Ethen Santana
 * Household with a preference in nothing
 */
public class Nothing extends Household{

	public Nothing(NeighborhoodGrid grid, int row, int column) {
		super(grid, row, column);
	}

	@Override
	public Sports getPreference() {
		return Sports.NOTHING;
	}

	@Override
	public Household next(NeighborhoodGrid newGrid, int month) {

		int[] preferences = new int[7];
		// Survey the surrounding households, counting preferences
		survey(preferences);
		
		Household h;
		int newInterestLevel;
		// Behaviors according to rules
		// 1. If there are more than 5 soccer households, change to soccer household with interest level 5
		if (preferences[6] > 5) {
			newInterestLevel = 5;
			h = new Soccer(newGrid, row, column, newInterestLevel);
		}
		// 2. If there are more than 4 football households, change to football household with interest level 0
		else if (preferences[3] > 4) {
			newInterestLevel = 0;
			h = new Football(newGrid, row, column, newInterestLevel);
		}
		// 3. If there are more than 3 basketball households, change to basketball with interest level 0
		else if (preferences[1] > 3) {
			newInterestLevel = 0;
			h = new Basketball(newGrid, row, column, newInterestLevel);
		}
		// 4. If there are more than 2 baseball households, change to baseball household with interest level 0
		else if (preferences[0] > 2) {
			newInterestLevel = 0;
			h = new Baseball(newGrid, row, column, newInterestLevel);
		}
		// 5. If there is more than 1 rugby household, change to rugby household with interest level 2
		else if (preferences[5] > 1) {
			newInterestLevel = 2;
			h = new Rugby(newGrid, row, column, newInterestLevel);
		}
		// 6. If there is at least one everything household, change to everything household
		else if (preferences[2] >= 1) {
			h = new Everything(newGrid, row, column);
		}
		// Otherwise, remains nothing household
		else {
			h = new Nothing(newGrid, row, column);
		}
		
		return h;
	}
	
	@Override
	public String toString() {
		return "N  ";
	}
}

