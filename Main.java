package org.example;

import java.lang.reflect.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Class.forName("org.example.Persona");

        // Imprimir constructores
        for (Constructor<?> c : clazz.getConstructors()) {
            System.out.println(c);
        }

        // Crear objeto
        Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
        Object persona = constructor.newInstance("Ana", 25);

        // Modificar atributo privado
        Field field = clazz.getDeclaredField("nombre");
        field.setAccessible(true);
        field.set(persona, "Carla");

        // Invocar método
        Method metodo = clazz.getMethod("saludar");
        metodo.invoke(persona);
    }
}