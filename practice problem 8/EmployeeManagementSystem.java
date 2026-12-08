
// ================= EMPLOYEE (PARENT CLASS) =================
abstract class Employee {
    protected String name;
    protected int id;
    protected String department;

    public Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    // Abstract method
    public abstract double calculatePay();

    public void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}


// ================= FULL TIME EMPLOYEE =================
class FullTimeEmployee extends Employee {

    private double fixedSalary;

    public FullTimeEmployee(String name, int id,
                             String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double calculatePay() {
        return fixedSalary;
    }
}


// ================= PART TIME EMPLOYEE =================
class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, int id,
                            String department,
                            double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}


// ================= CONTRACT EMPLOYEE =================
class ContractEmployee extends Employee {

    private String projectName;
    private double contractAmount;

    public ContractEmployee(String name, int id,
                            String department,
                            String projectName,
                            double contractAmount) {
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculatePay() {
        return contractAmount;
    }

    public void displayProject() {
        System.out.println("Project Name: " + projectName);
    }
}


// ================= MAIN CLASS =================
public class EmployeeManagementSystem {

    public static void main(String[] args) {

        // Creating Full-Time Employee
        FullTimeEmployee emp1 = new FullTimeEmployee(
            "Arif", 101, "IT", 50000
        );

        // Creating Part-Time Employee
        PartTimeEmployee emp2 = new PartTimeEmployee(
            "Rahim", 102, "HR", 500, 80
        );

        // Creating Contract Employee
        ContractEmployee emp3 = new ContractEmployee(
            "Karim", 103, "Development",
            "Website Development", 80000
        );

        // Polymorphism: Parent class references
        Employee[] employees = {emp1, emp2, emp3};

        System.out.println("===== EMPLOYEE SALARY DETAILS =====");

        for (Employee emp : employees) {

            System.out.println("\n-------------------------");

            emp.displayDetails();

            if (emp instanceof ContractEmployee) {
                ((ContractEmployee) emp).displayProject();
            }

            System.out.println("Salary: " + emp.calculatePay());
        }
    }
}
