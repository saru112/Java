package student;

import java.util.Scanner;

public class StudentPer extends StudentInfo {
    private int[] marks = new int[6];

    public void acceptDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Class: ");
        studentClass = sc.nextLine();

        System.out.println("Enter marks for 6 subjects:");
        int totalMarks = 0;
        for (int i = 0; i < 6; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            totalMarks += marks[i];
        }

        percentage = totalMarks / 6.0;
    }
}
