import java.util.ArrayList;
import java.util.Random;

public class ej03 {
    public static void main(String[] args) {

        Random rand = new Random();

        // Tamaño aleatorio entre 10 y 20
        int tamaño = rand.nextInt(11) + 10;

        ArrayList<Integer> lista = new ArrayList<>();

        // Llenar la lista con números aleatorios entre 0 y 100
        for (int i = 0; i < tamaño; i++) {
            lista.add(rand.nextInt(101));
        }

        // a) Mostrar contenido
        System.ou t.println("Lista inicial:");
        System.out.println(lista);

        // b) Calcular la suma
        int suma = 0;
        for (int num : lista) {
            suma += num;
        }
        System.out.println("Suma total: " + suma);

        // c) Borrar números pares
        lista.removeIf(num -> num % 2 == 0);

        System.out.println("Lista después de eliminar pares:");
        System.out.println(lista);

        // d) Reemplazar números divisibles por 3 con 0
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) % 3 == 0) {
                lista.set(i, 0);
            }
        }

        System.out.println("Lista después de reemplazar divisibles por 3 con 0:");
        System.out.println(lista);

        // e) Si aparece un valor divisible entre 5 insertar 555 en la posición anterior
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) % 5 == 0) {
                if (i > 0) {
                    lista.add(i, 555);
                    i++; // evitar bucle infinito
                }
            }
        }

        System.out.println("Lista después de insertar 555 antes de los divisibles por 5:");
        System.out.println(lista);
    }
}