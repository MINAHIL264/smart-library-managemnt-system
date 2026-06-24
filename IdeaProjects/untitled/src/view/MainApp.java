package view;

import controller.LibraryController;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        LibraryController controller = new LibraryController();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println(" WELCOME TO SMART LIBRARY SYSTEM ");
        System.out.println("=========================================");

        while (true) {
            System.out.println("\n1. Login\n2. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 2) {
                System.out.println("Exiting system...");
                break;
            }

            if (choice == 1) {
                System.out.print("Enter Username: ");
                String username = scanner.nextLine();
                System.out.print("Enter Password: ");
                String password = scanner.nextLine();


                String role = controller.loginUser(username, password);

                if (role == null) {
                    System.out.println(" Invalid credentials! Try again.");
                } else if (role.equalsIgnoreCase("Admin")) {
                    adminMenu(controller, scanner);
                } else if (role.equalsIgnoreCase("Student")) {

                    studentMenu(controller, scanner, username);
                }

            } else {
                System.out.println("Invalid option!");
            }
        }
        scanner.close();
    }

    private static void adminMenu(LibraryController controller, Scanner scanner) {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Return a Book");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4) break;

            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = scanner.nextLine();
                    controller.addBook(title, author);
                    break;
                case 2:
                    controller.viewBooks();
                    break;
                case 3:
                    System.out.print("Enter Book ID to Return: ");
                    int bookId = scanner.nextInt();
                    controller.returnBook(bookId);
                    break;
                default:
                    System.out.println(" Invalid Option!");
            }
        }
    }

    private static void studentMenu(LibraryController controller, Scanner scanner, String username) {
        while (true) {
            System.out.println("\n--- STUDENT MENU (" + username + ") ---");
            System.out.println("1. View Available Books");
            System.out.println("2. Issue a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 4) break;

            switch (choice) {
                case 1:
                    controller.viewBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = scanner.nextInt();
                    controller.issueBook(issueId, username);
                    break;
                case 3:
                    System.out.print("Enter Book ID to Return: ");
                    int returnId = scanner.nextInt();
                    controller.returnBook(returnId);
                    break;
                default:
                    System.out.println(" Invalid Option!");
            }
        }
    }
}