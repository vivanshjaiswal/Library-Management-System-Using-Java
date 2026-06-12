
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
      
        Scanner scanner = new Scanner(System.in);
        
        
        Library library = new Library();
        
    
        library.addBook(new Book(101, "Java Programming", "Herbert Schildt"));
        library.addBook(new Book(102, "Python 3", "Guido van Rossum"));
        library.addBook(new Book(103, "C++ Primer", "Bjarne Stroustrup"));
        library.addBook(new Book(104, "Web Development", "Jon Duckett"));
        
        System.out.println("\n" + "═".repeat(50));
        System.out.println("📚 WELCOME TO LIBRARY MANAGEMENT SYSTEM");
        System.out.println("═".repeat(50));
        
        
       
        
        boolean isRunning = true;
        
        while (isRunning) {
            
            
            System.out.println("\n" + "─".repeat(50));
            System.out.println("MAIN MENU");
            System.out.println("─".repeat(50));
            System.out.println("1. ➕ Add New Book");
            System.out.println("2. 📖 View All Books");
            System.out.println("3. 🔍 Search Book by ID");
            System.out.println("4. 📤 Issue Book");
            System.out.println("5. 📥 Return Book");
            System.out.println("6. 🗑️  Delete Book");
            System.out.println("7. ❌ Exit");
            System.out.println("─".repeat(50));
            System.out.print("Enter your choice (1-7): ");
            
            
          
            int choice = 0;
            
            
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); 
            } catch (Exception e) {
                System.out.println("\n❌ Invalid input! Please enter a number between 1-7");
                scanner.nextLine(); 
                continue;
            }
            
           
            switch (choice) {
                
             
                case 1:
                    System.out.println("\n" + "─".repeat(50));
                    System.out.println("➕ ADD NEW BOOK");
                    System.out.println("─".repeat(50));
                    
                    try {
                   
                        System.out.print("Enter Book ID: ");
                        int bookId = scanner.nextInt();
                        scanner.nextLine();  
                       
                        System.out.print("Enter Book Name: ");
                        String bookName = scanner.nextLine();
                        
                        
                        System.out.print("Enter Author Name: ");
                        String author = scanner.nextLine();
                        
                        
                        if (bookName.isEmpty() || author.isEmpty()) {
                            System.out.println("\n❌ Book name and author cannot be empty!");
                            break;
                        }
                        
                        
                        Book newBook = new Book(bookId, bookName, author);
                        library.addBook(newBook);
                        
                    } catch (Exception e) {
                        System.out.println("\n❌ Invalid input! Please try again.");
                        scanner.nextLine();
                    }
                    break;
                
                
                case 2:
                    library.viewAllBooks();
                    break;
                
                
                case 3:
                    System.out.println("\n" + "─".repeat(50));
                    System.out.println("🔍 SEARCH BOOK BY ID");
                    System.out.println("─".repeat(50));
                    
                    try {
                        System.out.print("Enter Book ID to search: ");
                        int searchId = scanner.nextInt();
                        scanner.nextLine();  // Buffer clear
                        
                       
                        Book foundBook = library.searchBookById(searchId);
                        
                        if (foundBook != null) {
                            System.out.println("\n✅ Book found!");
                            foundBook.displayBook();
                        } else {
                            System.out.println("\n❌ Book with ID " + searchId + " not found!");
                        }
                        
                    } catch (Exception e) {
                        System.out.println("\n❌ Invalid input! Please enter a valid Book ID.");
                        scanner.nextLine();
                    }
                    break;
                
          
                case 4:
                    System.out.println("\n" + "─".repeat(50));
                    System.out.println("📤 ISSUE BOOK");
                    System.out.println("─".repeat(50));
                    
                    try {
                        System.out.print("Enter Book ID to issue: ");
                        int issueId = scanner.nextInt();
                        scanner.nextLine();  // Buffer clear
                        
                        library.issueBook(issueId);
                        
                    } catch (Exception e) {
                        System.out.println("\n❌ Invalid input! Please enter a valid Book ID.");
                        scanner.nextLine();
                    }
                    break;
                
                
                
                case 5:
                    System.out.println("\n" + "─".repeat(50));
                    System.out.println("📥 RETURN BOOK");
                    System.out.println("─".repeat(50));
                    
                    try {
                        System.out.print("Enter Book ID to return: ");
                        int returnId = scanner.nextInt();
                        scanner.nextLine();  // Buffer clear
                        
                        library.returnBook(returnId);
                        
                    } catch (Exception e) {
                        System.out.println("\n❌ Invalid input! Please enter a valid Book ID.");
                        scanner.nextLine();
                    }
                    break;
                
                
             
                case 6:
                    System.out.println("\n" + "─".repeat(50));
                    System.out.println("🗑️  DELETE BOOK");
                    System.out.println("─".repeat(50));
                    
                    try {
                        System.out.print("Enter Book ID to delete: ");
                        int deleteId = scanner.nextInt();
                        scanner.nextLine();  // Buffer clear
                        
                        library.deleteBook(deleteId);
                        
                    } catch (Exception e) {
                        System.out.println("\n❌ Invalid input! Please enter a valid Book ID.");
                        scanner.nextLine();
                    }
                    break;
                
                
                
                case 7:
                    System.out.println("\n" + "═".repeat(50));
                    System.out.println("👋 Thank you for using Library Management System!");
                    System.out.println("   Total books in library: " + library.getTotalBooks());
                    System.out.println("═".repeat(50) + "\n");
                    
                    isRunning = false;  // Loop ko false karo taaki bahar aao
                    break;
                
           
                default:
                    System.out.println("\n❌ Invalid choice! Please enter a number between 1-7");
            }
        }
        
      
        
    }
}
