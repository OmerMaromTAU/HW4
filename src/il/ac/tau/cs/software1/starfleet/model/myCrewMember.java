package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myCrewMember implements CrewMember {
    protected int age;
    protected int yearsInService;
    protected String name;

    public myCrewMember(int age, int yearsInService, String name) {
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getYearsInService() {
        return yearsInService;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof myCrewMember cm) {
            return name.equals(cm.name);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}
