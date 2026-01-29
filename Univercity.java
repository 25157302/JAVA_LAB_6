public class Univercity {

    // Outer class data members
    String universityName;
    String location;

    // Constructor of outer class
    Univercity(String universityName, String location) {
        this.universityName = universityName;
        this.location = location;
    }

    // Inner class
    class Department {

        // Inner class data members
        String deptName;
        String hodName;

        // Constructor of inner class
        Department(String deptName, String hodName) {
            this.deptName = deptName;
            this.hodName = hodName;
        }

        // Method to display all details
        void displayDetails() {
            System.out.println("University Name: " + universityName);
            System.out.println("Location: " + location);
            System.out.println("Department Name: " + deptName);
            System.out.println("HOD Name: " + hodName);
        }
    }

    // Creating inner class object from outer class
    void createDepartment() {
        Department d = new Department("Computer Science", "Dr. Sharma");
        d.displayDetails();
    }

    // main method (program starts here)
    public static void main(String[] args) {

        Univercity u = new Univercity("ABC University", "Delhi");
        u.createDepartment();
    }
}
