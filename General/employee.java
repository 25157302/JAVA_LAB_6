package General;

public class employee {

    protected int empid;      // protected
    private String ename;     // private
    protected double basic;   // basic salary

    // Method to set employee details
    public void setDetails(int id, String name, double basicSalary) {
        empid = id;
        ename = name;
        basic = basicSalary;
    }

    // Public method to calculate earnings
    public double earnings() {
        double da = 0.80 * basic;   // 80% of basic
        double hra = 0.15 * basic;  // 15% of basic
        return basic + da + hra;
    }
}
