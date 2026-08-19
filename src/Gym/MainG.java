package Gym;

import Gym.Entidades.GimEntities.Gym;
import Gym.Entidades.GimEntities.GymMember;
import Gym.Excepciones.AccesDeniedException;
import Gym.Membresias.Membership;
import Gym.Membresias.PremiumMembership;
import Gym.Membresias.StandardMembership;

import java.util.ArrayList;
import java.util.List;

public class MainG {
    public static void main(String[] args) throws AccesDeniedException {
        Membership membershipStandart = new StandardMembership(100);
        Membership membership = new Membership(100);
        PremiumMembership premiumMembership = new PremiumMembership(100);
        GymMember member1 = new GymMember(1,"Juan", membershipStandart);
        GymMember member2 = new GymMember(2, "Ximena", premiumMembership);

        System.out.println(member1.getMembership().calculateMonthlyFee());
        System.out.println(member2.getMembership().calculateMonthlyFee());

        List<GymMember> listaSmartfit = new ArrayList<>();
        Gym gym = new Gym("Smartfit" ,"Carrera 25",
                25 );
        listaSmartfit.add(member1);
        try {
            gym.registerMember(member1);
            gym.registerMember(member2);
            //Prueba de que no se rompe el poder poner miembros fuera del método
            System.out.println(listaSmartfit);
            System.out.println(gym.getGymMemberList().toString());

            //Cambiar estados
            //este estaba falso y se va a cambiar a true, member 2 debería pasar
            gym.setMemberHasActiveMembershid(member2);
            member2.isHasActiveMembership();
            gym.checkIn(member2);

            System.out.println(GymMember.getTotalMembersRegistered());
            //esta estaba en falso y asi se queda entonces debería saltar la excepción
            gym.checkIn(member1);
        } catch (AccesDeniedException e ) {
            throw new AccesDeniedException("Acceso Denegado: " + e.getMessage());
        }

    }
}