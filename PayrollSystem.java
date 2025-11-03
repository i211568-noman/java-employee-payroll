import java.util.ArrayList;

public class PayrollSystem {
    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void printAll() {
        System.out.println("Employee Payroll:");
        for (Employee e : employees) {
            e.printEmployee();
        }
    }

    public double calculateTotalPayout() {
        double total = 0;
        for (Employee e : employees) {
            total += e.getSalary();
        }
        return total;
    }

    public static void main(String[] args) {
        PayrollSystem ps = new PayrollSystem();

        ps.addEmployee(new Employee("Muhammad", 1, 60000));
        ps.addEmployee(new Employee("Fatima", 2, 82000));
        ps.addEmployee(new Employee("Ali", 3, 45000));

        ps.printAll();
        System.out.println("Total Payout: " + ps.calculateTotalPayout());
    }
}
