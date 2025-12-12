import java.util.*;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setName(String name) { this.name = name; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class EmployeeManagement {
    private static Scanner sc = new Scanner(System.in);
    private static Map<Integer, Employee> employees = new HashMap<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. List Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: listEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
                case 6: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // Add employee
    private static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt(); sc.nextLine();

        if (employees.containsKey(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        employees.put(id, new Employee(id, name, dept, salary));
        System.out.println("Employee added successfully!");
    }

    // List employees
    private static void listEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("\n--- Employee List ---");
        for (Employee e : employees.values()) {
            System.out.println(e);
        }
    }

    // Search
    private static void searchEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee e = employees.get(id);
        if (e == null) System.out.println("Employee not found.");
        else System.out.println(e);
    }

    // Update
    private static void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt(); sc.nextLine();

        Employee e = employees.get(id);
        if (e == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("New Name: ");
        e.setName(sc.nextLine());
        System.out.print("New Department: ");
        e.setDepartment(sc.nextLine());
        System.out.print("New Salary: ");
        e.setSalary(sc.nextDouble());

        System.out.println("Employee updated successfully!");
    }

    // Delete
    private static void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();

        if (employees.remove(id) != null)
            System.out.println("Employee deleted successfully!");
        else
            System.out.println("Employee not found.");
    }
}
