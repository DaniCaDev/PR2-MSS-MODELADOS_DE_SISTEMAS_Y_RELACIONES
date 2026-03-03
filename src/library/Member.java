package library;

/**
 * Representa a una persona registrada en la biblioteca.
 *
 * Decisión de diseño: Member es una entidad simple e inmutable en cuanto
 * a sus datos (nombre e identificador). No almacena la lista de préstamos
 * del miembro; esa responsabilidad recae en Library, que gestiona las
 * colecciones del sistema de forma centralizada.
 */
public class Member {

    // Atributos privados – encapsulación total
    private String name;
    private String memberId;

    /**
     * Constructor: crea un miembro en estado válido.
     */
    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
    }

    // ──────────────── Getters ────────────────

    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }

    // ──────────────── Representación textual ────────────────

    /**
     * toString sobreescrito para facilitar la depuración y la salida
     * por consola durante las pruebas en Main.
     */
    @Override
    public String toString() {
        return "Member{" +
                "name='" + name + '\'' +
                ", memberId='" + memberId + '\'' +
                '}';
    }
}
