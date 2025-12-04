package src;
import java.io.Serializable;

public class Employee implements Serializable {
    private String name, id, designation, experience;
    private int age, ctc;

    public Employee() {}

    public Employee(String name, String id, String designation, int age, int ctc, String experience) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        this.age = age;
        this.ctc = ctc;
        this.experience = experience;
    }

    // Getters
    public String getId() { return id; }

    @Override
    public String toString() {
        return name + "\t" + id + "\t" + designation + "\t" + age + "\t" + ctc + "\t" + experience;
    }

    public String toFileString() {
        return name + " " + id + " " + designation + " " + age + " " + ctc + " " + experience;
    }

    public static Employee fromFileString(String record) {
        String[] parts = record.split(" ");
        return new Employee(
                parts[0], parts[1], parts[2],
                Integer.parseInt(parts[3]),
                Integer.parseInt(parts[4]),
                parts[5]
        );
    }

    public void input() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("\nEnter Name: ");
        name = sc.next();
        System.out.print("Enter Employee ID: ");
        id = sc.next();
        System.out.print("Enter Designation: ");
        designation = sc.next();
        System.out.print("Enter Age: ");
        age = sc.nextInt();
        System.out.print("Enter CTC: ");
        ctc = sc.nextInt();
        System.out.print("Enter Experience: ");
        experience = sc.next();
    }
}
