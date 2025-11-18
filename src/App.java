import controllers.BusquedaBinaria;
import controllers.PersonaController;
import models.Persona;
import views.ShowConsole;

public class App {
    public static void main(String[] args) throws Exception {
        ShowConsole showConsole = new ShowConsole();
        BusquedaBinaria busquedaBinaria = new BusquedaBinaria();
        PersonaController personaController = new PersonaController();
        int[] arreglo = new int[] {10, 2, 4, 6, 7, 8, 13, 20};

       System.out.println("Estudiante: Diana Borja");
        busquedaBinaria.sortBubbleMejorado(arreglo);
        Integer result = busquedaBinaria.busquedaBinaria(arreglo, 10);
        showConsole.showResult(result, 10);

        Persona[] people = new Persona[] {
                new Persona("Juan", 25),
                new Persona("Ana", 30),
                new Persona("Pedro", 20),
                new Persona("Maria", 28),
                new Persona("Luis", 22),
                new Persona("Carmen", 27),
                new Persona("Sofia", 24),
        };

        personaController.sortBubbleMejor(people);
        Persona buscado = personaController.findByName(people, "Juan");
        showConsole.showResult(buscado, "Juan");

        Persona buscado2 = personaController.findByAge(people, 24);
        showConsole.showResult2(buscado2, 24);

    }
}