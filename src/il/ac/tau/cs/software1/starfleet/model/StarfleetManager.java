package il.ac.tau.cs.software1.starfleet.model;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in
	 * descending order by
	 * fire power, and then in descending order by commission year, and finally in
	 * ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear(Collection<Spaceship> fleet) {
		return fleet.stream()
				.sorted(Comparator.comparing(Spaceship::getFirePower)
						.thenComparing(Spaceship::getCommissionYear)
						.reversed()
						.thenComparing(Spaceship::getName))
				.map(Spaceship::toString)
				.toList();
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the
	 * number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		return fleet.stream().collect(Collectors.toMap(
				s -> s.getClass().getSimpleName(),
				s -> 1,
				Integer::sum));
	}

	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of
	 * maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost(Collection<Spaceship> fleet) {
		return fleet.stream().mapToInt(Spaceship::getAnnualMaintenanceCost).sum();
	}

	/**
	 * Returns a set containing the names of all the fleet's weapons installed on
	 * any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		return fleet.stream()
				.filter(myBattleShip.class::isInstance)
				.map(myBattleShip.class::cast)
				.flatMap(bs -> bs.getWeapon().stream())
				.map(Weapon::getName)
				.collect(Collectors.toSet());
	}

	/*
	 * Returns the total number of crew-members serving on board of the given
	 * fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's
	 * ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to
	 * his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		return fleet.stream()
				.flatMap(s -> s.getCrewMembers().stream()
						.filter(Officer.class::isInstance)
						.map(Officer.class::cast)
						.max(Comparator.comparing(Officer::getRank))
						.map(o -> Map.entry(o, s))
						.stream())
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of
	 * its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences,
	 * and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer
	 * has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		return fleet.stream()
				.flatMap(s -> s.getCrewMembers().stream()
						.filter(Officer.class::isInstance)
						.map(Officer.class::cast)
						.map(Officer::getRank))
				.collect(Collectors.toMap(
						r -> r,
						s -> 1,
						Integer::sum))
				.entrySet().stream()
				.sorted(Map.Entry.<OfficerRank, Integer>comparingByValue()
						.thenComparing(Map.Entry.comparingByKey()))
				.toList();
	}
}
