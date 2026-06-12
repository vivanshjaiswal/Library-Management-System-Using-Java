import java.util.ArrayList;

public class Library {
    
    private ArrayList<Book> books;
    
    public Library() {
        this.books = new ArrayList<Book>();
        System.out.println("✅ Library System Initialized!");
    }
    
    public void addBook(Book book) {
        
        for (Book existingBook : books) {
            if (existingBook.getBookId() == book.getBookId()) {
                System.out.println("\n❌ ERROR: Book with ID " + book.getBookId() 
                                   + " already exists!");
                return;
            }
        }
        
        books.add(book);
        System.out.println("\n✅ Book '" + book.getBookName() + "' successfully added!");
        System.out.println("   Total books now: " + books.size());
    }
    
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("\n⚠️  No books in library yet!");
            return;
        }
        
        System.out.println("\n" + "═".repeat(50));
        System.out.println("📚 ALL BOOKS IN LIBRARY (" + books.size() + " books)");
        System.out.println("═".repeat(50));
        
        int count = 1;
        for (Book book : books) {
            System.out.println("\n[" + count + "] ");
            book.displayBook();
            count++;
        }
        
        System.out.println("═".repeat(50) + "\n");
    }
    
    public Book searchBookById(int bookId) {
        
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        
        return null;
    }
    
    public void issueBook(int bookId) {
        Book book = searchBookById(bookId);
        
        if (book == null) {
            System.out.println("\n❌ Book with ID " + bookId + " not found!");
            return;
        }
        
        if (book.isBookIssued()) {
            System.out.println("\n❌ Book '" + book.getBookName() 
                               + "' is already issued to someone!");
            return;
        }
        
        book.setIssued(true);
        System.out.println("\n✅ Book '" + book.getBookName() 
                          + "' has been issued successfully!");
    }
    
    public void returnBook(int bookId) {
        Book book = searchBookById(bookId);
        
        if (book == null) {
            System.out.println("\n❌ Book with ID " + bookId + " not found!");
            return;
        }
        
        if (!book.isBookIssued()) {
            System.out.println("\n❌ Book '" + book.getBookName() 
                               + "' is not issued, it's already available!");
            return;
        }
        
        book.setIssued(false);
        System.out.println("\n✅ Book '" + book.getBookName() 
                          + "' has been returned successfully!");
    }
    
    public void deleteBook(int bookId) {
        Book book = searchBookById(bookId);
        
        if (book == null) {
            System.out.println("\n❌ Book with ID " + bookId + " not found!");
            return;
        }
        
        if (book.isBookIssued()) {
            System.out.println("\n❌ Cannot delete '" + book.getBookName() 
                               + "' because it's currently issued!");
            System.out.println("   Please return it first.");
            return;
        }
        
        books.remove(book);
        System.out.println("\n✅ Book '" + book.getBookName() 
                          + "' has been deleted successfully!");
        System.out.println("   Remaining books: " + books.size());
    }
    
    public int getTotalBooks() {
        return books.size();
    }
}