package edu.iastate.cs2280.hw1;

/**
 * @author Ethen Santana
 * Sports household class with a preference in Everything
 */
public class Everything extends Household{

	public Everything(NeighborhoodGrid grid, int row, int column) {
		super(grid, row, column);
	}

	@Override
	public Sports getPreference() {
		return Sports.EVERYTHING;
	}

	@Override
	public Household next(NeighborhoodGrid newGrid, int month) {

		int[] preferences = new int[7];
		// Survey the surrounding households, counting preferences
		survey(preferences);
		
		Household h;
		int newInterestLevel;
		// Behaviors according to rules
		//1. If num of neighboring households with a soccer preference is at least 3 times the number of neighbors with everything preference, change to soccer household with an interest level of 3
		if (preferences[6] >= 3 * preferences[2]) {
			newInterestLevel = 3;
			h = new Soccer(newGrid, row, column, newInterestLevel);
		}
		// 2. If there are more than 3 football households, change to football with interest level 0
		else if (preferences[3] > 3) {
			newInterestLevel = 0;
			h = new Football(newGrid, row, column, newInterestLevel);
		}
		// 3. If the num of neighboring households with nothing preference is less than combined number of football and soccer, change to basketball with interest level 2
		else if (preferences[4] < preferences[3] + preferences[6]) {
			newInterestLevel = 2;
			h = new Basketball(newGrid, row, column, newInterestLevel);
		}
		// 4. If the number of neighboring rugby households is greater than the number of neighbors with everything preference, change to rugby with interest level 0
		else if (preferences[5] > preferences[2]) {
			newInterestLevel = 0;
			h = new Rugby(newGrid, row, column, newInterestLevel);
		}
		// 5. Otherwise, remains everything
		else {
			h = new Everything(newGrid, row, column);
		}
		
		return h;
	}
	
	@Override
	public String toString() {
		return "E  ";
	}
	

}
