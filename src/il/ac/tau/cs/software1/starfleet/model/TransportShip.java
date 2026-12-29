package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.stream.Collectors;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends mySpaceShip {
	private static final int BASE_MAINTENANCE_COST = 3000;
	private static final int MAINTENANCE_COST_PER_MEGATON_CARGO_CAPACITY = 5;
	private static final int MAINTENANCE_COST_PER_PASSENGER_CAPACITY = 3;

	private int cargoCapacity;
	private int passengerCapacity;

	public TransportShip(
			String name,
			int commissionYear,
			float maximalSpeed,
			Set<CrewMember> crewMembers,
			int cargoCapacity,
			int passengerCapacity) {
		int annualMaintenanceCost = BASE_MAINTENANCE_COST +
				cargoCapacity * MAINTENANCE_COST_PER_MEGATON_CARGO_CAPACITY +
				passengerCapacity * MAINTENANCE_COST_PER_PASSENGER_CAPACITY;
		super(name, commissionYear, maximalSpeed, crewMembers, annualMaintenanceCost, 0);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return passengerCapacity;
	}

	@Override
	public String toString() {
		return """
				%s
				\tCargoCapacity=%d
				\tPassengerCapacity=%d""".formatted(
				super.toString(),
				cargoCapacity,
				passengerCapacity);
	}
}
