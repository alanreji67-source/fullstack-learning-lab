import java.time.LocalDate;

public class Book {

    private String id;
    private String title;
    private String author;
    private LocalDate publicationDate;
    private String isbn;
    private String genre;
    private int rating;

    public Book(String id, String title, String author,
                LocalDate publicationDate, String isbn,
                String genre, int rating) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationDate = publicationDate;
        this.isbn = isbn;
        this.genre = genre;
        this.rating = rating;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getGenre() {
        return genre;
    }

    public int getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author
                + " | " + genre + " | Rating: " + rating;
    }
}