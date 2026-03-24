/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TareaUT8;

/**
 *
 * @author Mario
 */


import Util.ExcepcionISBN;
import Util.Util;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sca = new Scanner(System.in);
        Libro libro = null;

        int opcion;

        do {
            mostrarMenu();
            opcion = sca.nextInt();
            sca.nextLine();

            switch (opcion) {
                case 1:
                    libro = crearLibro(sca);
                    break;

                case 2:
                    if (libro == null) {
                        System.out.println("No hay ningún libro creado todavía.");
                    } else {
                        System.out.println(libro.getTitulo());
                    }
                    break;

                case 3:
                    if (libro == null) {
                        System.out.println("No hay ningún libro creado todavía.");
                    } else {
                        System.out.println(libro.getNumPaginas());
                    }
                    break;

                case 4:
                    if (libro == null) {
                        System.out.println("No hay ningún libro creado todavía.");
                    } else {
                        gestionarPrestamo(sca, libro);
                    }
                    break;

                case 5:
                    if (libro == null) {
                        System.out.println("No hay ningún libro creado todavía.");
                    } else {
                        System.out.println(libro.getAnios());
                    }
                    break;

                case 6:
                    if (libro == null) {
                        System.out.println("No hay ningún libro creado todavía.");
                    } else {
                        System.out.println(obtenerAutoria(libro));
                    }
                    break;

                case 7:
                    if (libro == null) {
                        System.out.println("No hay ningún libro creado todavía.");
                    } else {
                        System.out.println("Título: " + libro.getTitulo());
                        System.out.println("Autor/a: " + obtenerAutoria(libro));
                        System.out.println(estadoPrestamoTexto(libro.isPrestado()));
                    }
                    break;

                case 8:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

            System.out.println();

        } while (opcion != 8);

        sca.close();
    }

    private static void mostrarMenu() {
        System.out.println("1. Nuevo libro");
        System.out.println("2. Ver título");
        System.out.println("3. Ver Número de páginas");
        System.out.println("4. Gestionar el préstamo");
        System.out.println("5. Ver años que lleva publicado");
        System.out.println("6. Mostrar autoría");
        System.out.println("7. Mostrar ficha");
        System.out.println("8. Salir");
        System.out.print("Elige opción: ");
    }

    private static Libro crearLibro(Scanner sca) {
        try {
            System.out.print("Título: ");
            String titulo = sca.nextLine();
            if (!Util.validarTitulo(titulo)) {
                System.out.println("Error: el título debe tener al menos 1 carácter.");
                return null;
            }

            System.out.print("ISBN (13 dígitos): ");
            String isbn = sca.nextLine();
            Util.validarISBN(isbn);

            System.out.print("Número de páginas: ");
            int paginas = sca.nextInt();
            sca.nextLine();
            if (!Util.validarPaginas(paginas)) {
                System.out.println("Error: el número de páginas debe ser mayor que 0.");
                return null;
            }

            System.out.print("Año de publicación: ");
            int anio = sca.nextInt();
            sca.nextLine();
            if (!Util.validarAnioPublicacion(anio)) {
                System.out.println("Error: el año de publicación debe ser anterior al actual.");
                return null;
            }

            System.out.print("Nombre del autor/a (ENTER = Anónimo): ");
            String nombre = sca.nextLine();
            if (nombre == null || nombre.isEmpty()) {
                nombre = "Anónimo";
            }

            System.out.print("Apellido del autor/a (opcional): ");
            String apellido = sca.nextLine();

            System.out.print("Sinopsis: ");
            String sinopsis = sca.nextLine();

            Libro libro = new Libro();
            libro.setTitulo(titulo);
            libro.setIsbn(isbn);
            libro.setNumPaginas(paginas);
            libro.setAnioPublicacion(anio);
            libro.setNombreAutor(nombre);
            libro.setApellidoAutor(apellido);
            libro.setSinopsis(sinopsis);
            libro.setPrestado(false);

            System.out.println("Libro creado correctamente.");
            return libro;

        } catch (ExcepcionISBN e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    private static void gestionarPrestamo(Scanner sca, Libro libro) {
        System.out.println("Estado actual: " + estadoPrestamoTexto(libro.isPrestado()));
        System.out.print("¿El libro está disponible? (S/N): ");
        String resp = sca.nextLine().trim();

        if (resp.equalsIgnoreCase("S")) {
            libro.setPrestado(false);
            System.out.println("Actualizado: El libro está disponible.");
        } else if (resp.equalsIgnoreCase("N")) {
            libro.setPrestado(true);
            System.out.println("Actualizado: El libro NO está disponible (está prestado).");
        } else {
            System.out.println("Respuesta no válida. No se cambia el estado.");
        }
    }

    private static String obtenerAutoria(Libro libro) {
        String nombre = libro.getNombreAutor();
        String apellido = libro.getApellidoAutor();

        if (nombre == null || nombre.isEmpty()) {
            nombre = "Anónimo";
        }
        if (apellido == null) {
            apellido = "";
        }

        String autoria = (nombre + " " + apellido).trim();
        return autoria.isEmpty() ? "Anónimo" : autoria;
    }

    private static String estadoPrestamoTexto(boolean prestado) {
        if (prestado) {
            return "El libro NO está disponible (está prestado).";
        }
        return "El libro está disponible.";
    }
}
