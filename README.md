# Practica 2 - Sistema de Gestion de Biblioteca

## Descripcion

Sistema de gestion de biblioteca implementado en Java que modela las relaciones entre libros, miembros y prestamos. El proyecto demuestra composicion entre objetos, encapsulacion, uso de colecciones y reglas de negocio.

## Estructura del proyecto

```
src/
  Main.java                 Punto de entrada y pruebas
  library/
    Book.java               Modelo: libro del catalogo
    Member.java             Modelo: miembro registrado
    Loan.java               Relacion: prestamo libro-miembro
    Library.java            Sistema: gestiona colecciones y reglas
```

## Decisiones de diseno

### Book y Member (Ejercicio 1)
- Encapsulacion total: todos los atributos son private con acceso controlado via getters.
- Estado inicial valido: un libro nuevo siempre esta disponible (available = true).
- Member inmutable: una vez creado, sus datos no cambian. No almacena prestamos propios; esa responsabilidad es de Library.

### Loan (Ejercicio 2)
- Composicion de comportamiento: al crear un Loan, el constructor marca automaticamente el libro como no disponible. Al devolver, lo restaura.
- Proteccion contra devolucion doble: returnBook() comprueba si el prestamo ya esta inactivo antes de operar.
- Relacion temporal: Loan modela la asociacion entre un Book y un Member durante el periodo de prestamo.

### Library (Ejercicio 3)
- Agregador del dominio: Library centraliza toda la logica de negocio y gestiona tres colecciones internas (books, members, loans).
- No exposicion de colecciones internas: los metodos de consulta devuelven nuevas listas (copias), no referencias directas.
- Reglas de negocio en Library: las validaciones (libro disponible, limite de 2 prestamos por miembro) se implementan dentro de Library, no en Main.
- Limite configurable: MAX_LOANS_PER_MEMBER definido como constante para facilitar futuros cambios.

## Diagrama de relaciones

```
  Book  ----<  Loan  >----  Member
                |
         (relacion temporal)
                |
  Library gestiona colecciones de los tres
```

- Book almacena su disponibilidad.
- Loan conecta un Book con un Member y gestiona el cambio de estado.
- Library encapsula las colecciones y toda la logica de negocio.

## Como compilar y ejecutar

Compilar:

```bash
javac src/library/*.java src/Main.java -d out
```

Ejecutar:

```bash
java -cp out Main
```

Alternativa sin carpeta de salida:

```bash
javac src/**/*.java
java -cp src Main
```

## Pruebas incluidas en Main

El metodo main demuestra todas las funcionalidades requeridas:

- Crear 4 libros y 3 miembros (Ejercicio 1)
- Crear prestamo directo con Loan y verificar cambio de disponibilidad (Ejercicio 2)
- Devolucion de prestamo y devolucion doble (Ejercicio 2)
- 3 prestamos via Library (Ejercicio 3)
- Intento fallido por limite superado (Ejercicio 3)
- Intento fallido por libro no disponible (Ejercicio 3)
- Uso de hasAvailableBooks(), countActiveLoans(), isBookLoaned() (Ejercicio 3)
- Uso de getAvailableBooks(), getActiveLoans(), getLoansByMember() (Ejercicio 3)
- Devolucion via Library y verificacion de estado coherente (Ejercicio 3)
- Prestamo tras liberar cupo de un miembro (Ejercicio 3)

## Requisitos

- JDK 11 o superior (probado con JDK 21)
- IDE recomendado: IntelliJ IDEA, Eclipse o VS Code
