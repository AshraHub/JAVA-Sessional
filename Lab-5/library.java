class LibraryBook {
    String title;
    String author;
    String bookID;

    LibraryBook(String title, String author, String bookID) {
        this.title = title;
        this.author = author;
        this.bookID = bookID;
    }

    void displayBookInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Book ID: " + bookID);
        System.out.println();
    }
}

public class library {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook("Physics", "Ashrarul", "PHY II");
        LibraryBook book2 = new LibraryBook("Mathematics", "Tajri", "MATH IV");

        book1.displayBookInfo();
        book2.displayBookInfo();
    }
}