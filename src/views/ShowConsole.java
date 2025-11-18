package views;

import models.Persona;

public class ShowConsole {

    public void showResult(int resultado, int valorBuscado) {
    if (resultado != -1) {
        System.out.println("El número " + valorBuscado + " fue encontrado en:  " + resultado);
    } else {
        System.out.println("El número " + valorBuscado + " NO fue encontrado.");
    }
}


    public void showResult(Persona persona, String nombreBuscado) {
        if (persona != null) {
            System.out.println("Persona encontrada:");
            System.out.println("Nombre: " + persona.getNombre());
            System.out.println("Edad: " + persona.getEdad());
        } else {
            System.out.println("No existe una persona con el nombre: " + nombreBuscado);
        }
    }

    public void showResult2 (Persona persona, int age){
        if(persona != null){
            System.out.println("Persona encontrada: ");
            System.out.println("La persona con la edad " + persona.getEdad() + " es " + persona.getNombre());
        } else {
            System.out.println("No existe una persona con la edad de : " + age);
        }
    }
}