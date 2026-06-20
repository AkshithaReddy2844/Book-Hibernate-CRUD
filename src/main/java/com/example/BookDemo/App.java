package com.example.BookDemo;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDao dao = new BookDao();

        while (true) {

            System.out.println("\n===== Book MENU =====");
            System.out.println("1. Insert Book");
            System.out.println("2. Find Book By ID");
            System.out.println("3. Find All Books");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            switch (choice) {

                case 1:
                    Book b1 = new Book();
                    System.out.print("Enter Book Id: ");
                    b1.setId(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    b1.setTitle(sc.nextLine());

                    System.out.print("Enter Book Author: ");
                    b1.setAuthor(sc.nextLine());
                    
                    System.out.print("Enter Book Category: ");
                    b1.setCategory(sc.nextLine());
                    
                    System.out.print("Enter Book Price: ");
                    b1.setPrice(sc.nextDouble());
                    
                    System.out.println("Enter Available Copies: ");
                    b1.setAvailableCopies(sc.nextInt());

                    dao.insert(b1);
                    System.out.println("Book Inserted Successfully");
                    break;

                case 2:
                    System.out.print("Enter Book Id: ");
                    int id = sc.nextInt();

                    Book book= dao.findById(id);

                    if (book!= null) {
                        System.out.println(book);
                    } else {
                        System.out.println("Book Not Found");
                    }
                    break;

                case 3:
                    List<Book>books = dao.findAll();

                    for (Book b : books) {
                        System.out.println(b);
                    }
                    break;

                case 4:
                    Book b2 = new Book();

                    System.out.print("Enter Book Id: ");
                    b2.setId(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter New Book Name: ");
                    b2.setTitle(sc.nextLine());
                    System.out.print("Enter New Book Author: ");
                    b2.setAuthor(sc.nextLine());
                    System.out.print("Enter New Book Category: ");
                    b2.setCategory(sc.nextLine());
                    System.out.print("Enter New Book Price: ");
                    b2.setPrice(sc.nextDouble());
                    dao.update(b2);
                    System.out.println("Book Updated Successfully");
                    break;

                case 5:
                    System.out.print("Enter Book  Id: ");
                    int deleteId = sc.nextInt();

                    dao.delete(deleteId);
                    System.out.println("Book Deleted Successfully");
                    break;

                case 6:
                    System.out.println("Exiting Application...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}



