package library;

/**
 * Representa un libro del catálogo de la biblioteca.
 *
 * Decisión de diseño: el libro es responsable de almacenar su propio estado
 * de disponibilidad, pero la modificación de dicho estado se delega a las
 * clases que gestionan préstamos (Loan) y al sistema (Library), evitando
 * que se manipule directamente desde Main.
 */
public class Book {

    // Atributos privados – encapsulación total
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    /**
     * Constructor: crea un libro en estado válido.
     * Por defecto el libro está disponible (available = true).
     */
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true; // Un libro nuevo siempre está disponible
    }

    // ──────────────── Getters ────────────────

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    // ──────────────── Estado de disponibilidad ────────────────

    public boolean isAvailable() {
        return available;
    }

    /**
     * Modifica la disponibilidad del libro.
     * Este método es invocado por Loan al crear o devolver un préstamo,
     * no directamente desde Main.
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // ──────────────── Representación textual ────────────────

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", available=" + available +
                '}';
    }
}
