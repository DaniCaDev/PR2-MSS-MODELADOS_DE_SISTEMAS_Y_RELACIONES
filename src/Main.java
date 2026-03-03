import library.Book;
import library.Member;
import library.Loan;
import library.Library;

import java.util.List;

/**
 * Clase principal para probar el sistema de biblioteca.
 *
 * Aqui se demuestran todas las funcionalidades solicitadas:
 * - Creacion de libros y miembros (Ejercicio 1)
 * - Creacion de prestamos y devoluciones (Ejercicio 2)
 * - Gestion completa del sistema con Library (Ejercicio 3)
 *
 * Main solo consume los metodos expuestos por Library;
 * no implementa logica de filtrado ni manipula colecciones directamente.
 */
public class Main {

    public static void main(String[] args) {

        // ================================================================
        // EJERCICIO 1 - Book y Member (Modelo de dominio)
        // ================================================================
        System.out.println("========================================");
        System.out.println("  EJERCICIO 1 - Book y Member");
        System.out.println("========================================");

        Book book1 = new Book("Don Quijote", "Miguel de Cervantes", "978-0-14-243723-0");
        Book book2 = new Book("Cien Anios de Soledad", "Gabriel Garcia Marquez", "978-0-06-088328-7");
        Book book3 = new Book("1984", "George Orwell", "978-0-45-152493-5");
        Book book4 = new Book("El Principito", "Antoine de Saint-Exupery", "978-0-15-601219-5");

        System.out.println("--- Libros creados ---");
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
        System.out.println(book4);

        Member member1 = new Member("Ana Garcia", "M001");
        Member member2 = new Member("Carlos Lopez", "M002");
        Member member3 = new Member("Laura Martinez", "M003");

        System.out.println("--- Miembros creados ---");
        System.out.println(member1);
        System.out.println(member2);
        System.out.println(member3);

        // ================================================================
        // EJERCICIO 2 - Loan (Relacion entre entidades)
        // ================================================================
        System.out.println("=======================================");
        System.out.println("  EJERCICIO 2 - Loan");
        System.out.println("========================================");

        System.out.println("--- Crear prestamo directo ---");
        System.out.println("Disponibilidad de Don Quijote ANTES: " + book1.isAvailable());

        Loan loanDirecto = new Loan(book1, member1);
        System.out.println("Prestamo creado: " + loanDirecto);
        System.out.println("Disponibilidad de Don Quijote DESPUES: " + book1.isAvailable());

        System.out.println("--- Devolucion ---");
        loanDirecto.returnBook();
        System.out.println("Disponibilidad tras devolucion: " + book1.isAvailable());
        System.out.println("Prestamo activo: " + loanDirecto.isActive());

        System.out.println("--- Intento de devolucion doble ---");
        loanDirecto.returnBook();

        // ================================================================
        // EJERCICIO 3 - Library (Sistema con estado)
        // ================================================================
        System.out.println("========================================");
        System.out.println("  EJERCICIO 3 - Library");
        System.out.println("========================================");

        Library library = new Library();

        System.out.println("--- Anadir libros y miembros ---");
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addMember(member1);
        library.addMember(member2);
        library.addMember(member3);

        System.out.println("--- Prestamo 1: Ana -> Don Quijote ---");
        library.loanBook(book1, member1);

        System.out.println("--- Prestamo 2: Ana -> Cien Anios de Soledad ---");
        library.loanBook(book2, member1);

        System.out.println("--- Prestamo 3: Carlos -> 1984 ---");
        library.loanBook(book3, member2);

        System.out.println("--- Intento fallido: Ana -> El Principito (limite de 2) ---");
        library.loanBook(book4, member1);

        System.out.println("--- Intento fallido: Carlos -> Don Quijote (no disponible) ---");
        library.loanBook(book1, member2);

        // --- Consultas del sistema ---
        System.out.println("--- Consultas del sistema ---");

        System.out.println("Hay libros disponibles? " + library.hasAvailableBooks());
        System.out.println("Numero de prestamos activos: " + library.countActiveLoans());
        System.out.println("Esta prestado Don Quijote? " + library.isBookLoaned(book1));
        System.out.println("Esta prestado El Principito? " + library.isBookLoaned(book4));

        System.out.println("Libros disponibles:");
        List<Book> availableBooks = library.getAvailableBooks();
        for (Book b : availableBooks) {
            System.out.println("  - " + b.getTitle());
        }

        System.out.println("Prestamos activos:");
        List<Loan> activeLoans = library.getActiveLoans();
        for (Loan l : activeLoans) {
            System.out.println("  - " + l);
        }

        System.out.println("Prestamos activos de Ana:");
        List<Loan> anasLoans = library.getLoansByMember(member1);
        for (Loan l : anasLoans) {
            System.out.println("  - " + l);
        }

        System.out.println("Prestamos activos de Carlos:");
        List<Loan> carlosLoans = library.getLoansByMember(member2);
        for (Loan l : carlosLoans) {
            System.out.println("  - " + l);
        }

        // --- Devolucion a traves de Library ---
        System.out.println("--- Devolucion: Don Quijote ---");
        library.returnBook(book1);

        System.out.println("--- Estado tras devolucion ---");
        System.out.println("Prestamos activos: " + library.countActiveLoans());
        System.out.println("Esta prestado Don Quijote? " + library.isBookLoaned(book1));
        System.out.println("Don Quijote disponible? " + book1.isAvailable());

        System.out.println("--- Ahora Ana pide El Principito (tiene 1 activo, puede) ---");
        library.loanBook(book4, member1);

        // Estado final
        System.out.println("========================================");
        System.out.println("  ESTADO FINAL DEL SISTEMA");
        System.out.println("========================================");
        System.out.println("Libros disponibles: " + library.getAvailableBooks().size());
        for (Book b : library.getAvailableBooks()) {
            System.out.println("  - " + b.getTitle());
        }
        System.out.println("Prestamos activos: " + library.countActiveLoans());
        for (Loan l : library.getActiveLoans()) {
            System.out.println("  - " + l);
        }
        System.out.println("Hay libros disponibles? " + library.hasAvailableBooks());
    }
}
