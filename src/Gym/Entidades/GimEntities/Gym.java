package Gym.Entidades.GimEntities;

import Gym.Excepciones.AccesDeniedException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class Gym {
    private String gymName;
    private String direction;
    private List<GymMember> gymMemberList = new ArrayList<>();
    private int lockersCuantity;
    private List<Locker> lockerList = new ArrayList<>();

    public Gym(String gymName, String direction, int lockersCuantity) {
        this.gymName = gymName;
        this.direction = direction;
        this.lockersCuantity = lockersCuantity;
        for (int i = 0; i < lockersCuantity; i++) {
            lockerList.add(new Locker(i));
        }
    }

//GETTERS
    public String getGymName() {
        return gymName;
    }

    public String getDirection() {
        return direction;
    }

    public List<GymMember> getGymMemberList() {
        return Collections.unmodifiableList(gymMemberList);
    }

    public List<Locker> getLockerList() {
        return Collections.unmodifiableList(lockerList);
    }

//METHODS

    public void registerMember(GymMember gymMember){
        gymMemberList.add(gymMember);
    }

    public void checkIn(GymMember member) throws AccesDeniedException{
        if(!member.isHasActiveMembership()){
            throw new AccesDeniedException("El usuario no tiene una suscripcion activa");
        }
        System.out.println("Licencia del usuario " + member.getName() + " esta activa");
    }

    public void setMemberHasActiveMembershid(GymMember member){
        System.out.print("Escriba Y para decir si esta activa, N para decir que no lo esta: ");
        Scanner scanner = new Scanner(System.in);
        String decition = scanner.nextLine();
        if(decition.toLowerCase().equals("y")){
            member.setHasActiveMembership(true);
        } else if (decition.toLowerCase().equals("n")) {
            member.setHasActiveMembership(false);
        }else
            System.err.println("Eleccion Incorrecta");
    }

    @Override
    public String toString() {
        return "Gym{" +
                "gymName ='" + gymName + '\'' +
                ", direction ='" + direction + '\'' +
                ", gymMemberList =" + gymMemberList +
                ", lockersCuantity =" + lockersCuantity +
                ", lockerList =" + lockerList ;
    }
}
