package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class myBattleShip extends mySpaceShip {
    protected List<Weapon> weapons;

    public myBattleShip(
            String name,
            int commissionYear,
            float maximalSpeed,
            Set<? extends CrewMember> crewMembers,
            int annualMaintenanceCost,
            List<Weapon> weapons) {
        int extraFirePower = weapons.stream()
                .mapToInt(Weapon::getFirePower)
                .sum();
        super(name, commissionYear, maximalSpeed, crewMembers, annualMaintenanceCost, extraFirePower);
        this.weapons = new ArrayList<>(weapons);
    }

    public List<Weapon> getWeapon() {
        return new ArrayList<>(weapons);
    }

    protected static int getWeaponsAnnualMaintenanceCost(List<Weapon> weapons) {
        return weapons.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
    }

    protected static int getEnginesAnnualMaintenanceCost(float maximalSpeed, int speedFactor) {
        return (int) (speedFactor * maximalSpeed);
    }

    protected static int getCrewAnnualMaintenanceCost(Set<? extends CrewMember> crew, int crewFactor) {
        return crew.size() * crewFactor;
    }

    @Override
    public String toString() {
        String weaponsString = weapons.stream()
                .map(Weapon::toString)
                .collect(Collectors.joining(", "));

        return """
                %s
                \tWeaponArray=[%s]""".formatted(
                super.toString(), weaponsString);
    }
}
