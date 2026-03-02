package org.example;


import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        Aprendiz aprendiz1 = new Aprendiz("Felipe Lopez", 30, "1203458796", "felp.1302@gmail.com");
        Aprendiz aprendiz2 = new Aprendiz("Sara Poveda", 25, "1023479521", "saris25@gmail.com");
        Aprendiz aprendiz3 = new Aprendiz("Fernanda Gomez", 23, "1000458723", "fern105@gmail.com");

        ArrayList<Aprendiz> ficha = new ArrayList<>();
        ficha.add(aprendiz1);
        ficha.add(aprendiz2);
        ficha.add(aprendiz3);

        for (Aprendiz aprendiz : ficha) {
            System.out.println(aprendiz.presentarse());
        }

        aprendiz1.setCorreo("felipe524@outlook.com");

        System.out.println("Información actualizada de aprendiz1: " + aprendiz1.presentarse());

        try {
            aprendiz2.setCorreo("saris25gmail.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al actualizar correo de aprendiz2: " + e.getMessage());
        }
    }
}