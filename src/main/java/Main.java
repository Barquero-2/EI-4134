import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaCampus sistema = new SistemaCampus();
        sistema.ejecutar();
    }
}

class SistemaCampus {
    private final Scanner teclado = new Scanner(System.in);

    // Vector: ubicaciones disponibles en el campus.
    private final String[] lugares = {
        "Entrada", "Biblioteca", "Laboratorio", "Cafeteria", "Aula 1", "Topico"
    };

    // Matriz de adyacencia: 0 significa que no existe conexion directa.
    private final int[][] distancias = {
        {0, 4, 0, 3, 0, 0},
        {4, 0, 2, 0, 3, 0},
        {0, 2, 0, 4, 2, 0},
        {3, 0, 4, 0, 0, 5},
        {0, 3, 2, 0, 0, 3},
        {0, 0, 0, 5, 3, 0}
    };

    private final ListaSolicitudes historialSolicitudes = new ListaSolicitudes();
    private final Queue<Solicitud> colaAtencion = new LinkedList<>();
    private final Deque<String> pilaAcciones = new ArrayDeque<>();
    private int siguienteId = 1;

    public void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1: mostrarLugaresYMatriz(); break;
                case 2: registrarSolicitud(); break;
                case 3: atenderSolicitud(); break;
                case 4: verHistorialYDeshacer(); break;
                case 5: buscarRuta(); break;
                case 6: recomendarServicio(); break;
                case 7: mostrarSolicitudes(); break;
                case 8: ordenarTiempos(); break;
                case 9:
                    System.out.println("Solicitudes registradas (conteo recursivo): "
                            + historialSolicitudes.contarRecursivo());
                    break;
                case 0: System.out.println("Gracias por utilizar CampusSmart."); break;
                default: System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n========== CAMPUSSMART ==========");
        System.out.println("1. Ver lugares y matriz de distancias");
        System.out.println("2. Registrar solicitud");
        System.out.println("3. Atender siguiente solicitud (FIFO)");
        System.out.println("4. Ver ultima accion (LIFO)");
        System.out.println("5. Buscar ruta entre lugares (BFS)");
        System.out.println("6. Recomendar servicio (arbol de decision)");
        System.out.println("7. Mostrar historial de solicitudes (lista enlazada)");
        System.out.println("8. Ordenar tiempos de atencion (Merge Sort recursivo)");
        System.out.println("9. Contar solicitudes mediante recursion");
        System.out.println("0. Salir");
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = teclado.nextLine();
            try { return Integer.parseInt(entrada); }
            catch (NumberFormatException e) { System.out.println("Ingrese un numero valido."); }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }

    private void mostrarLugaresYMatriz() {
        System.out.println("\nLugares:");
        for (int i = 0; i < lugares.length; i++) {
            System.out.println(i + " - " + lugares[i]);
        }
        System.out.println("\nMatriz de distancias (unidades referenciales):");
        System.out.print("       ");
        for (int i = 0; i < lugares.length; i++) System.out.printf("%-12s", i);
        System.out.println();
        for (int i = 0; i < distancias.length; i++) {
            System.out.printf("%-7s", i);
            for (int j = 0; j < distancias[i].length; j++)
                System.out.printf("%-12s", distancias[i][j]);
            System.out.println();
        }
    }

    private void registrarSolicitud() {
        String estudiante = leerTexto("Nombre del estudiante: ");
        if (estudiante.isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }
        System.out.println("Tipo: 1 Academica | 2 Tecnica | 3 Salud | 4 Informacion");
        int tipo = leerEntero("Seleccione tipo: ");
        String nombreTipo = tipoSolicitud(tipo);
        int urgencia = leerEntero("Nivel de urgencia (1 baja, 2 media, 3 alta): ");
        if (urgencia < 1 || urgencia > 3) {
            System.out.println("Urgencia no valida. Se asignara nivel 1.");
            urgencia = 1;
        }

        Solicitud solicitud = new Solicitud(siguienteId++, estudiante, nombreTipo, urgencia);
        colaAtencion.offer(solicitud);
        historialSolicitudes.insertar(solicitud);
        pilaAcciones.push("Se registro la solicitud #" + solicitud.id + " de " + estudiante);
        System.out.println("Solicitud registrada y agregada a la cola de atencion.");
    }

    private String tipoSolicitud(int tipo) {
        switch (tipo) {
            case 1: return "Academica";
            case 2: return "Tecnica";
            case 3: return "Salud";
            case 4: return "Informacion";
            default: return "Informacion";
        }
    }

    private void atenderSolicitud() {
        Solicitud solicitud = colaAtencion.poll();
        if (solicitud == null) {
            System.out.println("No hay solicitudes pendientes.");
            return;
        }
        System.out.println("Atendiendo: " + solicitud);
        pilaAcciones.push("Se atendio la solicitud #" + solicitud.id);
    }

    private void verHistorialYDeshacer() {
        if (pilaAcciones.isEmpty()) {
            System.out.println("No hay acciones registradas.");
            return;
        }
        System.out.println("Ultima accion (tope de la pila): " + pilaAcciones.peek());
        System.out.println("La pila conserva las acciones en orden LIFO. Se retira la ultima accion? (1=Si, 0=No)");
        int opcion = leerEntero("Opcion: ");
        if (opcion == 1) {
            System.out.println("Accion retirada: " + pilaAcciones.pop());
        }
    }

    private void buscarRuta() {
        mostrarLugaresYMatriz();
        int origen = leerEntero("Indice del lugar de origen: ");
        int destino = leerEntero("Indice del destino: ");
        if (!indiceValido(origen) || !indiceValido(destino)) {
            System.out.println("Indice fuera de rango.");
            return;
        }
        int[] anterior = new int[lugares.length];
        Arrays.fill(anterior, -1);
        boolean[] visitado = new boolean[lugares.length];
        Queue<Integer> cola = new LinkedList<>();
        cola.offer(origen);
        visitado[origen] = true;

        // BFS recorre el grafo por niveles y encuentra una ruta con menos tramos.
        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == destino) break;
            for (int vecino = 0; vecino < lugares.length; vecino++) {
                if (distancias[actual][vecino] > 0 && !visitado[vecino]) {
                    visitado[vecino] = true;
                    anterior[vecino] = actual;
                    cola.offer(vecino);
                }
            }
        }
        if (!visitado[destino]) {
            System.out.println("No existe una ruta.");
            return;
        }
        LinkedList<Integer> ruta = new LinkedList<>();
        for (int paso = destino; paso != -1; paso = anterior[paso]) ruta.addFirst(paso);
        System.out.println("Ruta encontrada:");
        for (int i = 0; i < ruta.size(); i++) {
            System.out.print(lugares[ruta.get(i)]);
            if (i < ruta.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    private boolean indiceValido(int indice) {
        return indice >= 0 && indice < lugares.length;
    }

    private void recomendarServicio() {
        System.out.println("\nAsistente de recomendacion - arbol de decision");
        System.out.println("Que tipo de ayuda necesita?");
        System.out.println("1 Academica | 2 Tecnica | 3 Salud | 4 Informacion");
        int tipo = leerEntero("Tipo: ");
        System.out.println("La situacion es urgente? (1=Si, 0=No)");
        int urgente = leerEntero("Respuesta: ");

        // Arbol de decision basico: primero clasifica por tipo y luego por urgencia.
        String recomendacion;
        if (tipo == 3) {
            recomendacion = "Acudir al Topico.";
        } else if (tipo == 2) {
            recomendacion = urgente == 1
                    ? "Solicitar soporte tecnico prioritario en Laboratorio."
                    : "Registrar un ticket de soporte tecnico.";
        } else if (tipo == 1) {
            recomendacion = urgente == 1
                    ? "Contactar al docente o coordinacion academica."
                    : "Visitar la Biblioteca para recibir orientacion academica.";
        } else {
            recomendacion = "Acudir al modulo de Informacion en la Entrada.";
        }
        System.out.println("Recomendacion: " + recomendacion);
    }

    private void mostrarSolicitudes() {
        historialSolicitudes.mostrar();
        System.out.println("Pendientes en cola: " + colaAtencion.size());
    }

    private void ordenarTiempos() {
        int[] tiempos = {18, 7, 25, 12, 9, 30, 15};
        System.out.println("Tiempos originales: " + Arrays.toString(tiempos));
        mergeSort(tiempos, 0, tiempos.length - 1);
        System.out.println("Tiempos ordenados:  " + Arrays.toString(tiempos));
    }

    // Merge Sort recursivo: divide el arreglo y luego combina las partes ordenadas.
    private void mergeSort(int[] arreglo, int inicio, int fin) {
        if (inicio >= fin) return; // Caso base.
        int medio = (inicio + fin) / 2;
        mergeSort(arreglo, inicio, medio);
        mergeSort(arreglo, medio + 1, fin);
        combinar(arreglo, inicio, medio, fin);
    }

    private void combinar(int[] arreglo, int inicio, int medio, int fin) {
        int[] auxiliar = new int[fin - inicio + 1];
        int i = inicio, j = medio + 1, k = 0;
        while (i <= medio && j <= fin) {
            if (arreglo[i] <= arreglo[j]) auxiliar[k++] = arreglo[i++];
            else auxiliar[k++] = arreglo[j++];
        }
        while (i <= medio) auxiliar[k++] = arreglo[i++];
        while (j <= fin) auxiliar[k++] = arreglo[j++];
        for (int x = 0; x < auxiliar.length; x++) arreglo[inicio + x] = auxiliar[x];
    }
}

class Solicitud {
    int id;
    String estudiante;
    String tipo;
    int urgencia;

    Solicitud(int id, String estudiante, String tipo, int urgencia) {
        this.id = id;
        this.estudiante = estudiante;
        this.tipo = tipo;
        this.urgencia = urgencia;
    }

    public String toString() {
        return "#" + id + " | " + estudiante + " | " + tipo + " | urgencia " + urgencia;
    }
}

// Lista simplemente enlazada para conservar el historial de solicitudes.
class ListaSolicitudes {
    private Nodo cabeza;
    private static class Nodo {
        Solicitud dato;
        Nodo siguiente;
        Nodo(Solicitud dato) { this.dato = dato; }
    }

    public void insertar(Solicitud solicitud) {
        Nodo nuevo = new Nodo(solicitud);
        if (cabeza == null) cabeza = nuevo;
        else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
    }

    public void mostrar() {
        if (cabeza == null) {
            System.out.println("No hay solicitudes registradas.");
            return;
        }
        System.out.println("\nHistorial de solicitudes:");
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        }
    }

    public int contarRecursivo() {
        return contarDesde(cabeza);
    }

    private int contarDesde(Nodo actual) {
        if (actual == null) return 0; // Caso base.
        return 1 + contarDesde(actual.siguiente); // Llamada recursiva.
    }
}
