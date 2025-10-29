package libraryMgt;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library library = new Library();
        int choice;

        System.out.println("=====================================");
        System.out.println("       📚 LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=====================================");


        do {
            System.out.println("\n-------- MENU --------");
            System.out.println("1. Add a New Book");
            System.out.println("2. Upgrade Quantity of a Book");
            System.out.println("3. Search a Book");
            System.out.println("4. Show All Books");
            System.out.println("5. Register Student");
            System.out.println("6. Show All Registered Students");
            System.out.println("7. Check Out Book");
            System.out.println("8. Check In Book");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // consume newline


            switch (choice) {
                case 1:
                    System.out.print("Enter Book Title: ");
                    String title = input.nextLine();
                    System.out.print("Enter Author: ");
                    String author = input.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = input.nextInt();
                    input.nextLine();
                    library.addBook(new Book(title, author, qty));
                    break;

                case 2:
                    System.out.print("Enter Book Title to Upgrade: ");
                    String bookTitle = input.nextLine();
                    System.out.print("Enter Additional Quantity: ");
                    int addQty = input.nextInt();
                    input.nextLine();
                    library.upgradeBookQuantity(bookTitle, addQty);
                    break;

                case 3:
                    System.out.print("Enter Book Title to Search: ");
                    String searchTitle = input.nextLine();
                    library.searchBook(searchTitle);
                    break;

                case 4:
                    library.showAllBooks();
                    break;

                case 5:
                    System.out.print("Enter Student Name: ");
                    String name = input.nextLine();
                    System.out.print("Enter Student ID: ");
                    String id = input.nextLine();
                    library.registerStudent(new Student(name, id));
                    break;

                case 6:
                    library.showAllStudents();
                    break;

                case 7:
                    System.out.print("Enter Book Title to Check Out: ");
                    String borrowTitle = input.nextLine();
                    System.out.print("Enter Student ID: ");
                    String sid = input.nextLine();
                    library.checkOutBook(borrowTitle, sid);
                    break;

                case 8:
                    System.out.print("Enter Book Title to Check In: ");
                    String returnTitle = input.nextLine();
                    library.checkInBook(returnTitle);
                    break;

                case 9:
                    System.out.println("👋 Exiting Library System... Goodbye!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice. Try again.");
            }
        } while (choice != 9);

        input.close();
    }
}