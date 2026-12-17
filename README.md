# CampusSmart
## Sistema inteligente de gestión y rutas universitarias

### Descripción
CampusSmart es una aplicación de consola desarrollada en Java que simula la gestión de solicitudes y la orientación dentro de un campus. Integra estructuras de datos lineales y no lineales, algoritmos recursivos y una regla básica de decisión.

### Requisitos
- JDK 17 o superior.
- Apache NetBeans con soporte para proyectos Maven.

### Ejecución en Apache NetBeans
1. Descomprimir el proyecto.
2. Abrir Apache NetBeans.
3. Seleccionar **File > Open Project**.
4. Elegir la carpeta `CampusSmart`.
5. Esperar a que Maven cargue el proyecto.
6. Ejecutar el proyecto con **Run Project** o la tecla F6.
7. La clase principal es `Main`.

También puede ejecutarse desde una terminal ubicada en la carpeta del proyecto con:
```bash
mvn clean package
java -cp target/classes Main
```

### Estructuras y algoritmos implementados
| Elemento | Uso dentro del sistema |
|---|---|
| Vector | Almacena los nombres de las ubicaciones. |
| Matriz | Representa las conexiones y distancias del campus. |
| Lista enlazada | Conserva el historial de solicitudes. |
| Cola FIFO | Atiende solicitudes en orden de llegada. |
| Pila LIFO | Registra acciones recientes y permite retirar la última. |
| Recursividad | Cuenta solicitudes y divide el arreglo en Merge Sort. |
| Merge Sort | Ordena tiempos de atención. |
| Grafo y BFS | Encuentra una ruta por cantidad de tramos. |
| Árbol de decisión | Recomienda un servicio según tipo y urgencia. |

### Consideraciones técnicas
- La matriz utiliza `0` para indicar que no existe conexión directa.
- BFS encuentra una ruta con el menor número de aristas, no necesariamente la menor distancia total ponderada.
- La recomendación es un sistema de reglas demostrativo de IA básica; no es un modelo entrenado.
- Los datos se mantienen en memoria y se reinician al cerrar la aplicación.

### Evidencias:
1. Menú principal.
2. Vector de ubicaciones y matriz.
3. Registro de dos solicitudes.
4. Atención FIFO.
5. Historial LIFO.
6. Ruta BFS.
7. Recomendación del árbol de decisión.
8. Historial de lista enlazada.
9. Resultado de Merge Sort y conteo recursivo.

### Integrantes
Carlos Barquero Jara Mathias

### Docente
Wilder Julio Espinoza Bravo

### Video de exposición

--
