
public class Main {
    public static void main(){
        for(int row = 1; row<=4; row++){
            for(int col=1; col<=4; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

import java.util.ArrayList;
import java.util.Scanner;

class Book {

    int id;
    String name;
    String author;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }

    void displayBook() {
        System.out.println("Book ID: " + id);
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("------------------------");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, name, author));

                    System.out.println("Book Added Successfully!");
                    break;

                case 2:

                    if (books.isEmpty()) {
                        System.out.println("No books available!");
                    } else {

                        System.out.println("\n===== Book List =====");

                        for (Book b : books) {
                            b.displayBook();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Book b : books) {

                        if (b.id == searchId) {
                            b.displayBook();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Book Not Found!");
                    }

                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}

