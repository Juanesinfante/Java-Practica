package Gym.Entidades.GimEntities;

import Gym.Membresias.Membership;

import java.util.Objects;

public class GymMember {
    private int memberId;
    private String name;
    private Membership membership;
    private boolean hasActiveMembership;
    private static int totalMembersRegistered = 0;

    public GymMember(int memberId, String name, Membership membership) {
        this.memberId = memberId;
        this.name = name;
        this.membership = membership;
        totalMembersRegistered++;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public Membership getMembership() {
        return membership;
    }

    public boolean isHasActiveMembership() {
        return hasActiveMembership;
    }

    void setHasActiveMembership(boolean activeMembership){
        this.hasActiveMembership = activeMembership;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GymMember gymMember = (GymMember) o;
        return getMemberId() == gymMember.getMemberId();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getMemberId());
    }

    public static int getTotalMembersRegistered(){
        return totalMembersRegistered;
    }

    @Override
    public String toString() {
        return "GymMember: " +
                "memberId=" + memberId +
                ", name= '" + name + '\'' +
                ", membership= " + membership +
                ", hasActiveMembership= " + hasActiveMembership;
    }
}
