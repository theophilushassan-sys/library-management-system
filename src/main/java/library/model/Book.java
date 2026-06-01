package library.model;

public class Book extends LibraryItem {
    private String author;
    private String isbn;
    private Genre genre;

    public enum Genre {
        FICTION, NON_FICTION, SCIENCE, TECHNOLOGY, HISTORY, BIOGRAPHY, REFERENCE
    }

    public Book(String id, String title, String author, String isbn, int yearPublished, Genre genre) {
        super(id, title, yearPublished);
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be null or blank");
        }
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
    }

    @Override
    public String getType() {
        return "Book";
    }

    @Override
    public int getLoanPeriodDays() {
        return 21;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Author: %s, Genre: %s", author, genre);
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIsbn() { return isbn; }
    public Genre getGenre() { return genre; }
    public void setGenre(Genre genre) { this.genre = genre; }
}
