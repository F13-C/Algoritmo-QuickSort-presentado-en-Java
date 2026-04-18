import java.util.Random;

public class QuickSort {

    public static void quickSort(int[] arreglo, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = particion(arreglo, inicio, fin);

            quickSort(arreglo, inicio, indicePivote - 1);
            quickSort(arreglo, indicePivote + 1, fin);
        }
    }

    private static int particion(int[] arreglo, int inicio, int fin) {
        int pivote = arreglo[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {
            if (arreglo[j] <= pivote) {
                i++;

                int temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
            }
        }

        int temp = arreglo[i + 1];
        arreglo[i + 1] = arreglo[fin];
        arreglo[fin] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        int[] tamanos = {100, 500, 1000, 2000, 5000, 10000};
        Random random = new Random();

        System.out.println("Tamaño\tTiempo (ns)");

        for (int tam : tamanos) {
            int[] arreglo = new int[tam];

            for (int i = 0; i < tam; i++) {
                arreglo[i] = random.nextInt(100000);
            }

            long inicio = System.nanoTime();
            quickSort(arreglo, 0, arreglo.length - 1);
            long fin = System.nanoTime();

            System.out.println(tam + "\t" + (fin - inicio));
        }
    }
}