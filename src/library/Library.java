package library;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa la biblioteca como sistema que gestiona libros, miembros y prestamos.
 *
 * Decision de diseno: Library actua como agregador del dominio. Encapsula
 * tres colecciones (libros, miembros, prestamos) y expone metodos que operan
 * sobre ellas. Toda la logica de filtrado y reglas de negocio reside aqui,
 * no en Main. Los metodos de consulta devuelven copias de las listas para
 * evitar la exposicion directa de las colecciones internas.
 */
public class Library {

    // Colecciones internas del sistema
    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    // Constante: maximo de prestamos activos por miembro
    private static final int MAX_LOANS_PER_MEMBER = 2;

    /**
     * Constructor: inicializa las colecciones vacias.
     */
    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    // ===================== GESTION BASICA =====================

    /**
     * Anade un libro al catalogo de la biblioteca.
     */
    public void addBook(Book book) {
        books.add(book);
        System.out.println("  [OK] Libro anadido: " + book.getTitle());
    }

    /**
     * Registra un nuevo miembro en la biblioteca.
     */
    public void addMember(Member member) {
        members.add(member);
        System.out.println("  [OK] Miembro registrado: " + member.getName());
    }

    // ===================== PRESTAMOS =====================

    /**
     * Crea un prestamo entre un libro y un miembro.
     *
     * Reglas de negocio:
     * 1. El libro debe estar disponible.
     * 2. El miembro no puede tener mas de MAX_LOANS_PER_MEMBER prestamos activos.
     *
     * Devuelve true si el prestamo se realizo con exito, false en caso contrario.
     */
    public boolean loanBook(Book book, Member member) {
        // Regla 1: el libro debe estar disponible
        if (!book.isAvailable()) {
            System.out.println("  [ERROR] El libro \"" + book.getTitle()
                    + "\" no esta disponible.");
            return false;
        }

        // Regla 2: limite de prestamos activos por miembro
        long activeCount = getLoansByMember(member).size();
        if (activeCount >= MAX_LOANS_PER_MEMBER) {
            System.out.println("  [ERROR] " + member.getName()
                    + " ya tiene " + MAX_LOANS_PER_MEMBER
                    + " prestamos activos (limite alcanzado).");
            return false;
        }

        // Crear el prestamo (Loan marca el libro como no disponible)
        Loan loan = new Loan(book, member);
        loans.add(loan);
        System.out.println("  [OK] Prestamo creado: \"" + book.getTitle()
                + "\" -> " + member.getName());
        return true;
    }

    /**
     * Registra la devolucion de un libro.
     * Busca el prestamo activo correspondiente y delega la devolucion en Loan.
     */
    public boolean returnBook(Book book) {
        for (Loan loan : loans) {
            if (loan.isActive() && loan.getBook().equals(book)) {
                loan.returnBook();
                return true;
            }
        }
        System.out.println("  [ERROR] No se encontro un prestamo activo para \""
                + book.getTitle() + "\".");
        return false;
    }

    // ============= CONSULTAS SOBRE COLECCIONES =============

    /**
     * Devuelve la coleccion de libros disponibles.
     * Se devuelve una nueva lista (copia) para no exponer la coleccion interna.
     */
    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    /**
     * Devuelve la coleccion de prestamos activos.
     */
    public List<Loan> getActiveLoans() {
        List<Loan> active = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.isActive()) {
                active.add(loan);
            }
        }
        return active;
    }

    /**
     * Devuelve los prestamos activos de un miembro concreto.
     */
    public List<Loan> getLoansByMember(Member member) {
        List<Loan> memberLoans = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.isActive()
                    && loan.getMember().getMemberId().equals(member.getMemberId())) {
                memberLoans.add(loan);
            }
        }
        return memberLoans;
    }

    // ========= METODOS DERIVADOS DEL ESTADO DEL SISTEMA =========

    /**
     * Indica si existe al menos un libro disponible en el catalogo.
     */
    public boolean hasAvailableBooks() {
        for (Book book : books) {
            if (book.isAvailable()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Devuelve el numero total de prestamos activos en el sistema.
     */
    public int countActiveLoans() {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.isActive()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Indica si un libro concreto se encuentra actualmente prestado.
     */
    public boolean isBookLoaned(Book book) {
        for (Loan loan : loans) {
            if (loan.isActive() && loan.getBook().equals(book)) {
                return true;
            }
        }
        return false;
    }
}
