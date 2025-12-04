package src;
import java.io.*;
import java.util.*;

public class EmployeeManagement {

    private final String filename = "Employee_Record.txt";
    private Scanner sc = new Scanner(System.in);

    private void waitForEnter() {
        System.out.println("\nPress Enter to continue...");
        sc.nextLine();
    }

    public void menu() {
        while (true) {
            System.out.println("\n==============================");
            System.out.println(" EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add New Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Modify Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> insert();
                case 2 -> display();
                case 3 -> modify();
                case 4 -> search();
                case 5 -> removeRecord();
                case 6 -> {
                    System.out.println("Exiting system... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    public void insert() {
        Employee emp = new Employee();
        emp.input();

        try (FileWriter fw = new FileWriter(filename, true)) {
            fw.write(emp.toFileString() + "\n");
            System.out.println("\nEmployee record added successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file!");
        }
        waitForEnter();
    }

    public void display() {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("\nNo data found!");
            waitForEnter();
            return;
        }

        System.out.println("\n-------------------------------------------------------------");
        System.out.println("NAME\tID\tDESIGNATION\tAGE\tCTC\tEXPERIENCE");
        System.out.println("-------------------------------------------------------------");

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                Employee emp = Employee.fromFileString(fileScanner.nextLine());
                System.out.println(emp.toString());
            }
        } catch (Exception e) {
            System.out.println("Error reading file!");
        }

        waitForEnter();
    }

    public void modify() {
        System.out.print("\nEnter Employee ID to modify: ");
        String empId = sc.nextLine();

        List<Employee> employees = loadEmployees();
        boolean found = false;

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId().equals(empId)) {
                System.out.println("Enter new details:");
                Employee updated = new Employee();
                updated.input();
                employees.set(i, updated);
                found = true;
                break;
            }
        }

        saveEmployees(employees);

        System.out.println(found ? "\nEmployee updated successfully!" : "\nEmployee ID not found!");
        waitForEnter();
    }

    public void search() {
        System.out.print("\nEnter Employee ID to search: ");
        String empId = sc.nextLine();

        List<Employee> employees = loadEmployees();
        boolean found = false;

        for (Employee emp : employees) {
            if (emp.getId().equals(empId)) {
                System.out.println("\nEmployee Found:");
                System.out.println("-------------------------------------------------------------");
                System.out.println("NAME\tID\tDESIGNATION\tAGE\tCTC\tEXPERIENCE");
                System.out.println("-------------------------------------------------------------");
                System.out.println(emp);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("\nEmployee not found!");

        waitForEnter();
    }

    public void removeRecord() {
        System.out.print("\nEnter Employee ID to delete: ");
        String empId = sc.nextLine();

        List<Employee> employees = loadEmployees();
        boolean found = employees.removeIf(e -> e.getId().equals(empId));

        saveEmployees(employees);

        System.out.println(found ? "\nEmployee deleted successfully!" : "\nEmployee ID not found!");
        waitForEnter();
    }

    private List<Employee> loadEmployees() {
        List<Employee> list = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) return list;

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                list.add(Employee.fromFileString(fileScanner.nextLine()));
            }
        } catch (Exception ignored) {}

        return list;
    }

    private void saveEmployees(List<Employee> list) {
        try (FileWriter fw = new FileWriter(filename)) {
            for (Employee e : list) fw.write(e.toFileString() + "\n");
        } catch (IOException ignored) {}
    }
}


