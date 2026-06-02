import java.util.Scanner;

public class PetroDataApp {

    static int[] produccion = new int[30];
    static boolean datosIngresados = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {

            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    ingresarDatos(sc);
                    break;

                case 2:
                    verEstadisticas();
                    break;

                case 3:
                    buscarMeta(sc);
                    break;

                case 4:
                    verReporte();
                    break;

                case 5:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);

        sc.close();
    }

    public static void mostrarMenu() {

        System.out.println("\n===== MENU =====");
        System.out.println("1. Ingresar produccion diaria");
        System.out.println("2. Ver estadisticas");
        System.out.println("3. Buscar meta");
        System.out.println("4. Ver reporte");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    public static void ingresarDatos(Scanner sc) {

        for (int i = 0; i < 30; i++) {

            System.out.print("Dia " + (i + 1) + ": ");
            int valor = sc.nextInt();

            while (valor < 0 || valor > 5000) {
                System.out.print("Valor invalido. Ingrese nuevamente: ");
                valor = sc.nextInt();
            }

            produccion[i] = valor;
        }

        datosIngresados = true;
        System.out.println("Datos guardados.");
    }

    public static void verEstadisticas() {

        if (!datosIngresados) {
            System.out.println("Primero ingrese los datos.");
            return;
        }

        int total = 0;

        for (int x : produccion) {
            total += x;
        }

        double promedio = (double) total / 30;

        int mayor = produccion[0];
        int menor = produccion[0];
        int diaMayor = 1;
        int diaMenor = 1;

        for (int i = 0; i < 30; i++) {

            if (produccion[i] > mayor) {
                mayor = produccion[i];
                diaMayor = i + 1;
            }

            if (produccion[i] < menor) {
                menor = produccion[i];
                diaMenor = i + 1;
            }
        }

        System.out.println("\nESTADISTICAS");
        System.out.println("Total: " + total);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: Dia " + diaMayor + " = " + mayor);
        System.out.println("Menor: Dia " + diaMenor + " = " + menor);
    }

    public static void buscarMeta(Scanner sc) {

        if (!datosIngresados) {
            System.out.println("Primero ingrese los datos.");
            return;
        }

        System.out.print("Ingrese la meta: ");
        int meta = sc.nextInt();

        while (meta < 0) {
            System.out.print("Meta invalida. Ingrese nuevamente: ");
            meta = sc.nextInt();
        }

        boolean encontrado = false;

        for (int i = 0; i < 30; i++) {

            if (produccion[i] > meta) {

                System.out.println("El dia " + (i + 1)
                        + " supero la meta con "
                        + produccion[i] + " barriles.");

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Ningun dia supero la meta.");
        }
    }

    public static void verReporte() {

        if (!datosIngresados) {
            System.out.println("Primero ingrese los datos.");
            return;
        }

        System.out.println("\nREPORTE");

        for (int i = 0; i < 30; i++) {

            if (produccion[i] == 0) {
                continue;
            }

            if (produccion[i] >= 1500) {

                System.out.println("Dia " + (i + 1)
                        + " = "
                        + produccion[i]
                        + " ALTO");

            } else if (produccion[i] >= 800) {

                System.out.println("Dia " + (i + 1)
                        + " = "
                        + produccion[i]
                        + " MEDIO");

            } else {

                System.out.println("Dia " + (i + 1)
                        + " = "
                        + produccion[i]
                        + " BAJO");
            }
        }
    }
}