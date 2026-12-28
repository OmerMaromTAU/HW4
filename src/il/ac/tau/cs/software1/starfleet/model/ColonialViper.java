package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends myBattleShip {
	private static final int BASE_MAINTENANCE_COST = 4000;
	private static final int MAINTENANCE_COST_CREW_MEMBER_FACTOR = 500;
	private static final int MAINTENANCE_COST_ENGINE_SPEED_FACTOR = 500;

	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		int annualMaintenanceCost = BASE_MAINTENANCE_COST +
				getWeaponsAnnualMaintenanceCost(weapons) +
				getCrewAnnualMaintenanceCost(crewMembers, MAINTENANCE_COST_CREW_MEMBER_FACTOR) +
				getEnginesAnnualMaintenanceCost(maximalSpeed, MAINTENANCE_COST_ENGINE_SPEED_FACTOR);
		super(name, commissionYear, maximalSpeed, crewMembers, annualMaintenanceCost, weapons);
	}
}
