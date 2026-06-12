public class Book {
    
    private int bookId;
    private String bookName;
    private String author;
    private boolean isIssued;
    
    public Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.isIssued = false;
    }
    
    public int getBookId() {
        return bookId;
    }
    
    public String getBookName() {
        return bookName;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public boolean isBookIssued() {
        return isIssued;
    }
    
    public void setIssued(boolean issued) {
        isIssued = issued;
    }
    
    public void displayBook() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║          BOOK DETAILS              ║");
        System.out.println("╠════════════════════════════════════╣");
        
        System.out.printf("║ Book ID    : %-23d ║\n", bookId);
        System.out.printf("║ Book Name  : %-23s ║\n", bookName);
        System.out.printf("║ Author     : %-23s ║\n", author);
        
        String status = isIssued ? "❌ ISSUED" : "✅ AVAILABLE";
        System.out.printf("║ Status     : %-23s ║\n", status);
        
        System.out.println("╚════════════════════════════════════╝\n");
    }
}