package Marketing;

import General.employee;
import java.util.Scanner;

public class sales extends employee {

    // Method to calculate travelling allowance
    public double tallowance() {
        return 0.05 * earnings();   // 5% of total earnings
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        sales s = new sales();

        System.out.println("Enter the employee id and employee name");
        int id = sc.nextInt();
        String name = sc.next();

        System.out.println("Enter the basic salary");
        double basicSalary = sc.nextDouble();

        // Set details
        s.setDetails(id, name, basicSalary);

        // Calculate total earning
        double totalEarning = s.earnings() + s.tallowance();

        System.out.println("The emp id of the employee is " + s.empid);
        System.out.println("The total earning is " + totalEarning);
    }
}
