package Gym.Membresias;

public class Membership {

    protected double monthValue ;
    private static int duration = 30;


    public Membership(double monthValue) {
        this.monthValue = monthValue;

    }
    public static int getDuration() {
        return duration;
    }

    public double calculateMonthlyFee(){
        return monthValue;
    }

    @Override
    public String toString() {
        return "Membership" +
                "monthValue =" + monthValue ;
    }
}

