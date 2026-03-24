/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

/**
 *
 * @author Mario
 */


import java.time.LocalDate;

public class Util {

    private Util() {
    }

    public static void validarISBN(String isbn) throws ExcepcionISBN {
        if (isbn == null || isbn.length() != 13) {
            throw new ExcepcionISBN("ISBN incorrecto: debe tener 13 dígitos.");
        }

        for (int i = 0; i < isbn.length(); i++) {
            if (!Character.isDigit(isbn.charAt(i))) {
                throw new ExcepcionISBN("ISBN incorrecto: solo puede contener números.");
            }
        }
    }

    public static boolean validarTitulo(String titulo) {
        return titulo != null && titulo.length() > 0;
    }

    public static boolean validarPaginas(int paginas) {
        return paginas > 0;
    }

    public static boolean validarAnioPublicacion(int anio) {
        int actual = LocalDate.now().getYear();
        return anio < actual;
    }
}

