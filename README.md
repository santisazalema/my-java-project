# Inventory Manager (Java CLI & Swing GUI)

Object-oriented inventory management system built in **Java 17**, providing both a command-line interface (`Main`) and a desktop graphical interface (`MainGUI`) over a shared domain layer.

## Architecture
- `Producto.java`: Encapsulated domain entity with domain validation (`IllegalArgumentException`) on ID, name, stock quantity, and unit price.
- `Inventario.java`: Service/repository layer managing CRUD operations in memory and exposing read-only views (`Collections.unmodifiableList`).
- `Main.java`: Interactive console interface with safe numeric input parsing.
- `MainGUI.java`: Java Swing desktop application with live inventory view and modal input dialogs.

## Build & Run
```bash
javac -d out src/main/java/*.java
java -cp out Main
java -cp out MainGUI
```

## Author
**Santiago Isaza Lema** — [@santisazalema](https://github.com/santisazalema)
