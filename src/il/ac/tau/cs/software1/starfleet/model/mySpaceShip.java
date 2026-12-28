package il.ac.tau.cs.software1.starfleet.model;

import java.util.HashSet;
import java.util.Set;

public abstract class mySpaceShip implements Spaceship {
    private static final int BUILT_IN_FIRE_POWER = 10;

    protected String name;
    protected int commissionYear;
    protected float maximalSpeed;
    protected Set<CrewMember> crewMembers;
    protected int annualMaintenanceCost;
    protected int firePower;

    public mySpaceShip(
            String name,
            int commissionYear,
            float maximalSpeed,
            Set<? extends CrewMember> crewMembers,
            int annualMaintenanceCost,
            int extraFirePower) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = new HashSet<>(crewMembers);
        this.annualMaintenanceCost = annualMaintenanceCost;
        this.firePower = BUILT_IN_FIRE_POWER + extraFirePower;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public int getFirePower() {
        return firePower;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return new HashSet<>(crewMembers);
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return annualMaintenanceCost;
    }
}
