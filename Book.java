public class Book {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private String genre;
    private BorrowingHistory borrowingHistory;

    public Book(String title, String author, String isbn, int publicationYear, String genre) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.borrowingHistory = new BorrowingHistory(); // Initialisation de la liste chaînée [cite: 29]
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getPublicationYear() { return publicationYear; }
    public String getGenre() { return genre; }
    public BorrowingHistory getBorrowingHistory() { return borrowingHistory; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public void setGenre(String genre) { this.genre = genre; }

    @Override
    public String toString() {
        return "Livre [" + isbn + "] : " + title + " par " + author + " (" + publicationYear + ") - " + genre;
    }
}