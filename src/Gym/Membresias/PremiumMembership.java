package Gym.Membresias;

public class PremiumMembership extends Membership{
    private static String type = "Premium";
    private static String description = "Membresia de 30 dias con acceso al gimnasio y al Spa";
    private static final double premium_charge = 20.0;

    public PremiumMembership(double monthValue) {
        super(monthValue);
    }

    public static String getDescription() {
        return description;
    }

    public static String getType() {
        return type;
    }

    @Override
    public double calculateMonthlyFee(){
        return monthValue + premium_charge;
    }

    @Override
    public String toString() {
        return "PremiumMembership: " +
                "monthValue=" + (int)monthValue +
                " dolars";
    }
}
