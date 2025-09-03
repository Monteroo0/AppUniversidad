/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion.universidad;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 *
 * @author camper
 */
public class GeneradorDNI {
    private static final Set<Integer> usados = new HashSet<>();
    private static final Random random = new Random();

    public static int generarDNI() {
        int dni;
        do {
            dni = 10000000 + random.nextInt(90000000); // 8 dÃgitos
        } while (usados.contains(dni)); // repetir si ya existe

        usados.add(dni);
        return dni;
    }
}