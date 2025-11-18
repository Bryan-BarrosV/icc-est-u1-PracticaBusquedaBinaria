
package controllers;

import models.Persona;

public class PersonaController {
    
    public void sortBubbleMejor(Persona[] persona) {
        boolean intercambiado;

        for (int i = 0; i < persona.length - 1; i++) {
            intercambiado = false;

            for (int j = 0; j < persona.length - 1 - i; j++) {
                if (persona[j].getNombre().compareTo(persona[j + 1].getNombre()) > 0) {
                    Persona temp = persona[j];
                    persona[j] = persona[j + 1];
                    persona[j + 1] = temp;
                    intercambiado = true;
                }
            }
            if (!intercambiado)
                break;
        }

    }

    public Persona findByName(Persona[] persona, String nombre) {
        int izquierda = 0;
        int derecha = persona.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;

            int comparacion = persona[medio].getNombre().compareTo(nombre);

            if (comparacion == 0) {
                return persona[medio];
            }

            if (comparacion < 0) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return null;
    }


  public Persona findByAge(Persona[] persona, int age) {
    for (int i = 0; i < persona.length; i++) {
        int posicion = i;
        for (int j = i + 1; j < persona.length; j++) {
            if (persona[j].getEdad() > persona[posicion].getEdad()) {
                posicion = j;
            }
        }
        if (posicion != i) {
            Persona temp = persona[i];
            persona[i] = persona[posicion];
            persona[posicion] = temp;
        }
    }

    int izquierda = 0;
    int derecha = persona.length - 1;

    while (izquierda <= derecha) {
        int medio = izquierda + (derecha - izquierda) / 2;
        int comparacion = persona[medio].getEdad();

        for (int i = izquierda; i <= derecha; i++) {
            System.out.print(persona[i].getEdad() + " | ");
        }
        System.out.println();
        
        System.out.print("bajo=" + izquierda + ", alto=" + derecha + ", centro=" + medio + ", valorCentro=" + comparacion);

        if (comparacion == age) {
            System.out.println(" --> ENCONTRADO");
            return persona[medio];

        } else if (comparacion > age) {
            System.out.println(" --> DERECHA");
            izquierda = medio + 1;
        } else { 
            System.out.println(" --> IZQUIERDA");
            derecha = medio - 1;
        }
    }
    return null;
}

}
