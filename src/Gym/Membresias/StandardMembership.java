package Gym.Membresias;

public class StandardMembership extends Membership {

    private static String type = "Standart";
    private static String description = "Membresia de 30 dias con solo acceso al gimnasio";

    public StandardMembership(double monthValue) {
        super(monthValue);
    }

    public static void setType(String type) {
        StandardMembership.type = type;
    }

    public static String getDescription() {
        return description;
    }

    public static String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "StandardMembership" +
                "monthValue=" + monthValue ;
    }
}
