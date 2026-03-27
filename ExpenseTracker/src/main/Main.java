package main;

import dao.*;
import model.*;

import java.sql.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int userId;

        while (true) {
            System.out.println("\n1.Register\n2.Login\n3.Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Password: ");
                String pass = sc.nextLine();

                userId = UserDAO.register(new User(name, email, pass));
                System.out.println("User ID: " + userId);

            } else if (choice == 2) {
                sc.nextLine();
                System.out.print("Email: ");
                String email = sc.nextLine();
                System.out.print("Password: ");
                String pass = sc.nextLine();

                userId = UserDAO.login(email, pass);

                if (userId != -1) {
                    System.out.println("✅ Login Success!");

                    while (true) {
                        System.out.println("\n1.Add\n2.View\n3.Report\n4.Logout");
                        int c = sc.nextInt();

                        if (c == 1) {
                            System.out.print("Category ID: ");
                            int cat = sc.nextInt();

                            System.out.print("Amount: ");
                            double amt = sc.nextDouble();

                            sc.nextLine();
                            System.out.print("Type (income/expense): ");
                            String type = sc.nextLine();

                            System.out.print("Description: ");
                            String desc = sc.nextLine();

                            TransactionDAO.addTransaction(
                                new Transaction(userId, cat, amt, type,
                                new Date(System.currentTimeMillis()), desc)
                            );

                        } else if (c == 2) {
                            TransactionDAO.viewTransactions(userId);

                        } else if (c == 3) {
                            TransactionDAO.report(userId);

                        } else break;
                    }
                } else {
                    System.out.println("❌ Invalid Login!");
                }

            } else break;
        }
    }
}
