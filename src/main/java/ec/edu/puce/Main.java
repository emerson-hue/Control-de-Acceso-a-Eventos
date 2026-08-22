package ec.edu.puce;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ControlAcceso control = new ControlAcceso();

        System.out.println("=== CONTROL DE ACCESO A EVENTO DEPORTIVO ===");
        System.out.println("Aforo máximo: 5 personas");

        // Mientras haya cupo, seguimos pidiendo datos
        while (control.contador < control.asistentes.length) {

            System.out.println("\nCupos disponibles: " + (control.asistentes.length - control.contador));
            System.out.print("Ingrese el nombre del asistente (o escriba 'salir'): ");
            String nombre = sc.nextLine();

            if (nombre.equalsIgnoreCase("salir")) {
                break;
            }

            System.out.print("Ingrese la edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            control.validarIngreso(nombre, edad);
        }

        // Al terminar, mostramos los resultados finales
        control.imprimirLista();
        System.out.println("\nTotal recaudado: $" + control.calcularTotal());

        sc.close();
    }
}

// Clase simple que representa a un asistente del evento
class Asistente {

    // Atributos (los datos que guarda cada asistente)
    String nombre;
    int edad;
    double pago;

    // Constructor: se ejecuta cuando creamos un nuevo Asistente
    public Asistente(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.pago = 0;
    }
}

// Esta clase controla el ingreso de asistentes al evento
class ControlAcceso {

    // Arreglo de tamaño fijo (aforo = 5 personas). No se usa ArrayList.
    Asistente[] asistentes = new Asistente[5];

    // Contador de cuántas personas han ingresado
    int contador = 0;

    // Precio fijo de la entrada
    double precioEntrada = 15.0;

    // Método que intenta ingresar a una persona
    public void validarIngreso(String nombre, int edad) {

        // 1. Verificar si ya no hay cupo
        if (contador >= asistentes.length) {
            System.out.println("ACCESO DENEGADO: el aforo ya está lleno.");
            return;
        }

        // 2. Verificar si es mayor de edad
        if (edad < 18) {
            System.out.println("ACCESO DENEGADO: " + nombre + " es menor de edad.");
            return;
        }

        // 3. Si pasa las validaciones, se crea el asistente y se guarda en el arreglo
        Asistente nuevo = new Asistente(nombre, edad);
        nuevo.pago = precioEntrada;

        asistentes[contador] = nuevo;
        contador = contador + 1;

        System.out.println("ACCESO PERMITIDO: " + nombre + " ha ingresado.");
    }

    // Método que imprime la lista de asistentes que sí ingresaron
    public void imprimirLista() {
        System.out.println("\n--- Lista de asistentes ingresados ---");

        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + ". " + asistentes[i].nombre + " - " + asistentes[i].edad + " años - Pagó $" + asistentes[i].pago);
        }
    }

    // Método que calcula el total recaudado sumando los pagos
    public double calcularTotal() {
        double total = 0;

        for (int i = 0; i < contador; i++) {
            total = total + asistentes[i].pago;
        }

        return total;
    }
}