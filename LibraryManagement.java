package Projects.Day10;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagement {
    ArrayList<Book>books=new ArrayList<>();
    private final Scanner sc;

    public LibraryManagement(Scanner sc) {
        this.sc = sc;
    }
    void addBook(){
        System.out.println("Enter Book ID :");
        int bookId=sc.nextInt();
        if (bookId<=0){
            System.out.println("Book ID must be greater than 0 !");
        }else{
            boolean exists=false;
            for (Book b:books){
                if (b.getBookId()==bookId){
                    System.out.println("Book ID already exists !");
                    exists=true;
                    break;
                }

            }
            if(!exists){
                sc.nextLine();
                System.out.println("Enter Book Title : ");
                String title=sc.nextLine();
                if (title.trim().isEmpty()){
                    System.out.println("Book title cannot be empty!");
                }else {
                    books.add(new Book(bookId,title));
                    System.out.println("Book added successfully!");
                }


            }

        }




    }
    void displayBooks(){
        if (books.isEmpty()){
            System.out.println("No books available");
        }else{
            System.out.println("Id\tTitle\tissue status");
            for (Book b:books){
                System.out.println(b.getBookId()+"\t"+b.getTitle()+"\t"+b.isIssued());
            }
        }
    }
    void searchBook(){
        System.out.println("Enter Book Id :");
        int id=sc.nextInt();
        boolean found=false;
        for (Book b:books){
            if (b.getBookId()==id){
                System.out.println("Book ID: " + b.getBookId());
                System.out.println("Book Title: " + b.getTitle());
                System.out.println("Book Issue Status: " + b.isIssued());
                found=true;
                break;
            }
        }
        if (!found){
            System.out.println("Book not found!");
        }

    }

    void issueBook(){
        System.out.println("Enter Book ID :");
        int id=sc.nextInt();
        boolean issues=false;
        for (Book b:books){
            if (b.getBookId()==id){
                issues=true;
                if (b.isIssued()==false){
                    b.setIssued(true);
                    System.out.println("Book issued successfully");
                }else{
                    System.out.println("Book is already issued!");
                }
                break;
            }
        }if (!issues){
            System.out.println("Book not found!");
        }

    }

    //returnBook
    void returnBook(){
        System.out.println("Enter Book Id :");
        int id=sc.nextInt();
        boolean issue=false;
        for (Book b:books){
            if (b.getBookId()==id){
                issue=true;
                if (b.isIssued()){
                    b.setIssued(false);
                    System.out.println("Book returned successfully!");
                }else{
                    System.out.println("Book is not issued!");
                }
                  break;
            }
        }
        if (!issue){
            System.out.println("Book not found!");
        }
    }

}
