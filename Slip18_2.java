package Slip1;

import java.util.Scanner;

class Player1 {
    String name;
    int noi;    // Number of innings
    int non;    // Number of not out innings
    int truns;  // Total runs
    float avg;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        name = sc.nextLine();

        System.out.print("Enter number of innings: ");
        noi = sc.nextInt();

        System.out.print("Enter number of not out innings: ");
        non = sc.nextInt();

        System.out.print("Enter total runs: ");
        truns = sc.nextInt();

        // Calculate average
        if (noi - non != 0) {
            avg = (float) truns / (noi - non);
        } else {
            avg = truns; // or set avg to 0 if you want
        }
    }

    void display() {
        System.out.printf("Name: %-15s | Innings: %-3d | Not Out: %-3d | Runs: %-5d | Average: %.2f\n",
                name, noi, non, truns, avg);
    }
}

public class Slip18_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        Player1[] players = new Player1[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Enter details for Player " + (i + 1) + " ---");
            players[i] = new Player1();
            players[i].accept();
        }

        // Sort players by average in descending order
        sort(players, n);

        // Display sorted list
        System.out.println("\n--- Player List Sorted by Batting Average ---");
        for (Player1 p : players) {
            p.display();
        }
    }

    public static void sort(Player1[] players, int n) {
        Player1 temp;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (players[i].avg < players[j].avg) {
                    temp = players[i];
                    players[i] = players[j];
                    players[j] = temp;
                }
            }
        }
    }
}
