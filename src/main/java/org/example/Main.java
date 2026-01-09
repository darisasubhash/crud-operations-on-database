package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CRUDQueries queri=new CRUDQueries();
        while(true){
            System.out.println("Enter 1 to Create User Table ");
            System.out.println("Enter 2 to Add new User to Table ");
            System.out.println("Enter 3 to Fetch User by userid ");
            System.out.println("Enter 4 to Create Book Table ");
            System.out.println("Enter 5 to Add Book to Table ");
            System.out.println("Enter 6 to Fetch Book by bookid ");
            System.out.println("Enter 7 to Create Issue Records Table");
            System.out.println("Enter 8 to Add Issue Record to Table");
            System.out.println("Enter 9 to Exit");
            Scanner scan=new Scanner(System.in);
            int number=scan.nextInt();
            switch(number){
                case 1:queri.CreateUserTable();
                break;
                case 2:queri.addUser();
                break;
                case 3:queri.fetchUserByUserId();
                break;
                case 4:queri.createBookTable();
                break;
                case 5:queri.addBook();
                break;
                case 6:queri.fetchBookByBookId();
                break;
                case 7:queri.createIssueTable();
                break;
                case 8:queri.addIssueRecord();
                break;
                case 9:System.exit(0);
                default:System.out.println("Invalid choice");
            }
        }
    }

}