package Slip1;


import java.util.Scanner;

class Customer {
    int custno;
    String custname;
    String contactnumber;
    String custaddr;

    public Customer(int custno, String custname, String contactnumber, String custaddr) {
        this.custno = custno;
        this.custname = custname;
        this.contactnumber = contactnumber;
        this.custaddr = custaddr;
    }

    public void display() {
        System.out.println("Customer Number : " + custno);
        System.out.println("Customer Name   : " + custname);
        System.out.println("Contact Number  : " + contactnumber);
        System.out.println("Customer Address: " + custaddr);
        System.out.println("----------------------------------");
    }
}

public class Slip29_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        sc.nextLine();

        Customer[] customers = new Customer[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for customer " + (i + 1));

            System.out.print("Customer Number: ");
            int custno = sc.nextInt();
            sc.nextLine();

            System.out.print("Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Contact Number: ");
            String contact = sc.nextLine();

            System.out.print("Customer Address: ");
            String address = sc.nextLine();

            customers[i] = new Customer(custno, name, contact, address);
        }

        System.out.print("\nEnter contact number to search: ");
        String searchContact = sc.nextLine();

        boolean found = false;

        for (Customer c : customers) {
            if (c.contactnumber.equals(searchContact)) {
                System.out.println("\nCustomer found:");
                c.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Customer with contact number " + searchContact + " not found.");
        }
    }
}
