import java.util.*;

public class LibraryManager {
    static Scanner sc = new Scanner(System.in);
    static String[] title = new String[0];
    static String[] author = new String[0];
    static String[] isbn = new String[0];
    static boolean[] available = new boolean[0];
    static int count = 0;

    public static void main(String[] args) {
        while(true) {
            System.out.println("\n+============ Welcome To Library Management System =============+\n");
            System.out.println("1. Add Book\t\t2. Search Title\n3. Search Author\t4. Search ISBN\n5. Remove Book\t\t6. Borrow Book\n7. Return Book\t\t8. Display All Books\n9. Exit\n");
            
            System.out.print("Enter Your Choice : ");
            int ch = sc.nextInt();
            sc.nextLine();
            
            if(ch == 1) addBook();
            else if(ch == 2) searchTitle();
            else if(ch == 3) searchAuthor();
            else if(ch == 4) searchISBN();
            else if(ch == 5) removeBook();
            else if(ch == 6) borrowBook();
            else if(ch == 7) returnBook();
            else if(ch == 8) displayAll();
            else if(ch == 9) {
                System.out.println("bye");
                System.exit(0);
            }
            else System.out.println("Wrong choice!");
        }
    }

    static void addBook() {        
        System.out.print("Enter title: ");
        String newTitle = sc.nextLine();
        System.out.print("Enter author: ");
        String newAuthor = sc.nextLine();
        System.out.print("Enter ISBN: ");
        String newIsbn = sc.nextLine();
        
        title = Arrays.copyOf(title, title.length + 1);
        author = Arrays.copyOf(author, author.length + 1);
        isbn = Arrays.copyOf(isbn, isbn.length + 1);
        available = Arrays.copyOf(available, available.length + 1);
        
        title[count] = newTitle;
        author[count] = newAuthor;
        isbn[count] = newIsbn;
        available[count] = true;
        
        count++;
        System.out.println("Book added!");
    }

    static void searchTitle() {
        System.out.print("Enter title: ");
        String search = sc.nextLine();
        boolean found = false;
        
        for(int i=0; i<count; i++) {
            if(title[i].equalsIgnoreCase(search)) {
                System.out.println("Found: " + title[i] + " : " + author[i]);
                found = true;
            }
        }
        if(!found) System.out.println("No book found!");
    }

    static void searchAuthor() {
        System.out.print("Enter author: ");
        String search = sc.nextLine();
        boolean found = false;
        
        for(int i=0; i<count; i++) {
            if(author[i].equalsIgnoreCase(search)) {
                System.out.println("Found: " + title[i] + " : " + author[i]);
                found = true;
            }
        }
        if(!found) System.out.println("No book found!");
    }

    static void searchISBN() {
        System.out.print("Enter ISBN: ");
        String search = sc.nextLine();
        
        for(int i=0; i<count; i++) {
            if(isbn[i].equals(search)) {
                System.out.println("Found: " + title[i] + " : " + author[i]);
                return;
            }
        }
        System.out.println("No book found!");
    }

    static void removeBook() {
        System.out.print("Enter ISBN: ");
        String rem = sc.nextLine();
        
        for(int i=0; i<count; i++) {
            if(isbn[i].equals(rem)) {
                String[] newTitle = new String[count - 1];
                String[] newAuthor = new String[count - 1];
                String[] newIsbn = new String[count - 1];
                boolean[] newAvailable = new boolean[count - 1];
                
                for(int j=0; j<i; j++) {
                    newTitle[j] = title[j];
                    newAuthor[j] = author[j];
                    newIsbn[j] = isbn[j];
                    newAvailable[j] = available[j];
                }
                
                for(int j=i+1; j<count; j++) {
                    newTitle[j-1] = title[j];
                    newAuthor[j-1] = author[j];
                    newIsbn[j-1] = isbn[j];
                    newAvailable[j-1] = available[j];
                }
                
                title = newTitle;
                author = newAuthor;
                isbn = newIsbn;
                available = newAvailable;
                
                count--;
                System.out.println("Book removed!");
                return;
            }
        }
        System.out.println("No book found!");
    }

    static void borrowBook() {
        System.out.print("Enter ISBN: ");
        String bor = sc.nextLine();
        
        for(int i=0; i<count; i++) {
            if(isbn[i].equals(bor)) {
                if(available[i]) {
                    available[i] = false;
                    System.out.println("Book borrowed!");
                } else {
                    System.out.println("Book not available!");
                }
                return;
            }
        }
        System.out.println("No book found!");
    }

    static void returnBook() {
        System.out.print("Enter ISBN: ");
        String ret = sc.nextLine();
        
        for(int i=0; i<count; i++) {
            if(isbn[i].equals(ret)) {
                if(!available[i]) {
                    available[i] = true;
                    System.out.println("Book returned!");
                } else {
                    System.out.println("This book not borrowed!");
                }
                return;
            }
        }
        System.out.println("No book found!");
    }

    static void displayAll() {
        if(count == 0) {
            System.out.println("No books!");
            return;
        }
        
        System.out.println("\nAll Books:");
        for(int i=0; i<count; i++) {
            System.out.println((i+1) + ". " + title[i] + " - " + author[i] + 
                             " - " + (available[i] ? "Available" : "Borrowed"));
        }
    }
}
