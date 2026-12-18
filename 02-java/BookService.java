import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookService {

    private final List<Book> books = new ArrayList<>();

    private int sequence = 1;

    // Generate unique book ID
    private String generateId() {
        return String.format("B-%03d", sequence++);
    }

    // Add a new book
    public Book addBook(String title, String author,
                        LocalDate publicationDate,
                        String isbn, String genre, int rating) {

        if (title == null || title.isBlank() || title.length() > 100) {
            throw new IllegalArgumentException("Invalid title");
        }

        if (author == null || author.isBlank() || author.length() > 50) {
            throw new IllegalArgumentException("Invalid author");
        }

        if (publicationDate == null) {
            throw new IllegalArgumentException("Publication date is required");
        }

        if (isbn == null || !isbn.matches("[0-9]{13}")) {
            throw new IllegalArgumentException("ISBN must contain 13 digits");
        }

        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        if (genre == null || !List.of("Fiction", "Non-Fiction",
                "Mystery", "Fantasy", "Romance", "Sci-Fi",
                "Others").contains(genre)) {
            throw new IllegalArgumentException("Invalid genre");
        }

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                throw new IllegalArgumentException("Book already exists");
            }
        }

        Book book = new Book(generateId(), title, author,
                publicationDate, isbn, genre, rating);

        books.add(book);

        return book;
    }

    // Get all books
    public List<Book> getAllBooks() {
        return List.copyOf(books);
    }

    // Find book by ID
    public Book getBookById(String id) {

        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }

        throw new IllegalArgumentException("Book not found");
    }

    // Delete book by ID
    public boolean deleteBook(String id) {

        Book book = getBookById(id);

        return books.remove(book);
    }
}