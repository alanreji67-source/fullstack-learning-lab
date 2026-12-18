import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookService service = new BookService();

        while (true) {

            System.out.println("\n===== BOOK MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Find Book by ID");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter title: ");
                        String title = sc.nextLine().trim();

                        System.out.print("Enter author: ");
                        String author = sc.nextLine().trim();

                        System.out.print("Publication date (yyyy-MM-dd): ");
                       LocalDate date = LocalDate.parse(sc.nextLine().trim());

                        System.out.print("Enter ISBN: ");
                        String isbn = sc.nextLine().trim();

                        System.out.print("Enter genre: ");
                        String genre = sc.nextLine().trim();

                        System.out.print("Enter rating (1-5): ");
                        int rating = Integer.parseInt(sc.nextLine().trim());

                        Book book = service.addBook(
                            title, author, date, isbn, genre, rating
                        );

                        System.out.println("Book added successfully!");
                        System.out.println(book);
                        break;

                    case 2:
                        if (service.getAllBooks().isEmpty()) {
                            System.out.println("No books available.");
                        } else {
                            for (Book b : service.getAllBooks()) {
                                System.out.println(b);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter book ID: ");
                        String id = sc.nextLine();

                        System.out.println(service.getBookById(id));
                        break;

                    case 4:
                        System.out.print("Enter book ID: ");
                        String deleteId = sc.nextLine();

                        service.deleteBook(deleteId);

                        System.out.println("Book deleted successfully!");
                        break;

                    case 5:
                        System.out.println("Exiting application...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}