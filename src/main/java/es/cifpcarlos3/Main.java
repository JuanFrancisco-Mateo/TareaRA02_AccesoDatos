package es.cifpcarlos3;

import es.cifpcarlos3.dao.ProfesorDAO;
import es.cifpcarlos3.dao.impl.ProfesorDAOImpl;
import es.cifpcarlos3.model.Modulo;
import es.cifpcarlos3.model.Profesor;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String FILE_PATH = "datos_modulos.txt";
    private static final List<Modulo> modulos = new ArrayList<>();
    // Usamos la interfaz DAO
    private static final ProfesorDAO profesorDAO = new ProfesorDAOImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 1. Cargar módulos del fichero
        cargarModulos();

        // 2. Menú
        int opcion;
        do {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> listarModulosConProfesor();
                case 2 -> anadirProfesor();
                case 3 -> eliminarProfesor();
                case 4 -> listarProfesoresBD();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void cargarModulos() {
        Path path = Paths.get(FILE_PATH);
        if (!Files.exists(path)) {
            System.err.println("ERROR: No se encuentra " + FILE_PATH + " en la raíz del proyecto.");
            return;
        }

        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length >= 3) {
                    String nombre = partes[0].trim();
                    int horas = Integer.parseInt(partes[1].trim());
                    String dni = partes[2].trim();
                    modulos.add(new Modulo(nombre, horas, dni));
                }
            }
            System.out.println(">> Se cargaron " + modulos.size() + " módulos del fichero TXT.");
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error leyendo fichero: " + e.getMessage());
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENÚ TAREA 2 ---");
        System.out.println("1) Listar módulos (con cruce de datos BD)");
        System.out.println("2) Añadir profesor");
        System.out.println("3) Eliminar profesor");
        System.out.println("4) Listar todos los profesores (BD)");
        System.out.println("0) Salir");
        System.out.print("Elige opción: ");
    }

    private static void listarModulosConProfesor() {
        System.out.println("\n--- LISTADO DE MÓDULOS ---");
        System.out.printf("%-45s %-10s %-30s%n", "MÓDULO", "HORAS", "PROFESOR");
        System.out.println("-".repeat(85));

        for (Modulo m : modulos) {
            // Aquí llamamos al DAO para buscar en BD
            Profesor p = profesorDAO.obtenerPorDni(m.getDniProfesor());

            String infoProfesor;
            if (p != null) {
                infoProfesor = p.getNombre() + " " + p.getApellidos();
            } else {
                infoProfesor = "FALTA EN BD (" + m.getDniProfesor() + ")";
            }

            System.out.printf("%-45s %-10d %-30s%n",
                    m.getNombre(), m.getHoras(), infoProfesor);
        }
    }

    private static void anadirProfesor() {
        System.out.println("\n--- AÑADIR PROFESOR ---");
        System.out.print("DNI: "); String dni = scanner.nextLine().trim();
        System.out.print("Nombre: "); String nom = scanner.nextLine().trim();
        System.out.print("Apellidos: "); String ape = scanner.nextLine().trim();
        System.out.print("Teléfono: "); String tel = scanner.nextLine().trim();

        Profesor p = new Profesor(dni, nom, ape, tel);
        profesorDAO.insertar(p);
    }

    private static void eliminarProfesor() {
        System.out.println("\n--- ELIMINAR PROFESOR ---");
        System.out.print("DNI a eliminar: ");
        String dni = scanner.nextLine().trim();
        profesorDAO.eliminar(dni);
    }

    private static void listarProfesoresBD() {
        System.out.println("\n--- PROFESORES EN BD ---");
        List<Profesor> lista = profesorDAO.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("(Base de datos vacía)");
        } else {
            lista.forEach(System.out::println);
        }
    }
}
