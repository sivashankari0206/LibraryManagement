
package Projects.Day10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryManagement a = new LibraryManagement(sc);

        while (true) {
            System.out.println("======== LIBRARY MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");

            if (sc.hasNextInt()) {
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> a.addBook();
                    case 2 -> a.displayBooks();
                    case 3 -> a.searchBook();
                    case 4 -> a.issueBook();
                    case 5 -> a.returnBook();
                    case 6 -> {
                        System.out.println("Thank you!");
                        sc.close();
                        return;
                    }
                    default -> System.out.println(
                            "Enter a valid number from 1 to 6"
                    );
                }

            } else {
                System.out.println("Please enter a valid number!");
                sc.next();
            }
        }
    }
}
