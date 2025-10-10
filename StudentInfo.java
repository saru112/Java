package student;

public class StudentInfo {
    protected int rollNo;
    protected String name;
    protected String studentClass;
    protected double percentage;

    public void displayInfo() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Class: " + studentClass);
        System.out.println("Percentage: " + percentage + "%");
    }
}
