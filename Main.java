import java.util.HashMap;
import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    
		HashMap<String, Integer> hashTable = new HashMap<>();
		Scanner input = new Scanner(System.in);
		
		hashTable.put("Harry Potter",10);
		hashTable.put("Percy Jackson",20);
		hashTable.put("The Hobbit",20);
      
        System.out.println("1. Search Book");
        System.out.println("2. Add Book");
        System.out.println("3. Delete Book");

        System.out.println("Enter Your Choice: ");
        int num = input.nextInt();
        input.nextLine();

      

      
     switch (num) {
            case 1: {
                // Display available books
                System.out.println("\nAvailable Books:");
                for (String book : hashTable.keySet()) {
                    System.out.println("- " + book);
                }

                System.out.print("\nEnter your book: ");
                String book = input.nextLine();

                if (hashTable.containsKey(book)) {
                    System.out.println("Book '" + book + "' is on shelf " + hashTable.get(book));
                } else {
                    System.out.println("Not Found!");
                }
                break;
            }

            case 2: {
                // Add a new book using Scanner
                System.out.println("\nAdd a New Book");

                System.out.print("Enter book title: ");
                String bookname = input.nextLine();

                System.out.print("Enter shelf number: ");
                int bookshelf = input.nextInt();
                input.nextLine(); // consume leftover newline

                hashTable.put(bookname, bookshelf);
                System.out.println("Book '" + bookname + "' added to shelf " + bookshelf);

             
                System.out.println("\n Updated Book List:");
                for (String book : hashTable.keySet()) {
                    System.out.println("- " + book);
                }
                break;
            }
            
            case 3: {
                
                for(String book: hashTable.keySet()) {
                    System.out.println("- " + book);
                }
                
                
                System.out.println("Delete a book: ");
                String bookname = input.nextLine();
                
                hashTable.remove(bookname);
                
                for(String book: hashTable.keySet()) {
                    System.out.println("- " + book);
                }
                
                break;
            }
        }
     }
}