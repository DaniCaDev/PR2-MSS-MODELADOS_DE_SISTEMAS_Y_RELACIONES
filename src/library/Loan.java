package library;

/**
 * Representa el prestamo activo de un libro concreto a un miembro.
 *
 * Decision de diseno: Loan modela la relacion temporal entre un Book y un
 * Member. Al crearse, el prestamo marca automaticamente el libro como no
 * disponible (composicion de comportamiento). La devolucion invierte ese
 * estado. Se incluye proteccion contra devoluciones duplicadas.
 */
public class Loan {

    private Book book;
    private Member member;
    private boolean active;

    /**
     * Constructor: crea un prestamo activo y marca el libro como no disponible.
     */
    public Loan(Book book, Member member) {
        this.book = book;
        this.member = member;
        this.active = true;
        this.book.setAvailable(false);
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public boolean isActive() {
        return active;
    }

    /**
     * Registra la devolucion del libro.
     * Regla de negocio: no se puede devolver un prestamo ya devuelto.
     */
    public void returnBook() {
        if (!active) {
            System.out.println("  [AVISO] El prestamo de \"" + book.getTitle()
                    + "\" ya fue devuelto anteriormente.");
            return;
        }
        this.active = false;
        this.book.setAvailable(true);
        System.out.println("  [OK] Libro \"" + book.getTitle()
                + "\" devuelto correctamente por " + member.getName() + ".");
    }

    @Override
    public String toString() {
        return "Loan{book='" + book.getTitle() + "', member='" + member.getName()
                + "', active=" + active + "}";
    }
}
