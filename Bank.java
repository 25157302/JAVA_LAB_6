public class Bank {


    double rateOfInterest = 5.0;

    // Static member
    static String bankName = "ABC Bank";

    // Static nested class
    static class InterestCalculator {


        static double calculateSI(double principal, double time, double rate) {


            System.out.println("Bank Name: " + bankName);

            return (principal * time * rate) / 100;
        }
    }

    // main method
    public static void main(String[] args) {

        double principal = 1000;
        double time = 2;
        double rate = 5;

        double si = InterestCalculator.calculateSI(principal, time, rate);

        System.out.println("Simple Interest is: " + si);
    }
}
