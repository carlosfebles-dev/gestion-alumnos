package com.cesur.gestionalumnos;

import com.cesur.gestionalumnos.model.Alumno;
import com.cesur.gestionalumnos.repository.AlumnoJsonRepository;
import com.cesur.gestionalumnos.repository.AlumnoRepository;
import com.cesur.gestionalumnos.service.AlumnoService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Path ruta = Path.of("datos", "alumnos.txt");

        AlumnoRepository repository = new AlumnoRepository(ruta);
        AlumnoJsonRepository jsonRepository = new AlumnoJsonRepository();
        AlumnoService service = new AlumnoService(repository, jsonRepository);
        int opt = 0;

        do {
            mostrarMenu();
            try {
                opt = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Introduzca una opción válida.");
                sc.nextLine();
                opt = -1;
            }
            switch (opt) {
                case 1:
                    registrarAlumno(sc, service);
                    break;

                case 2:
                    mostrarAlumnos(service);
                    break;

                case 3:
                    bucarAlumnos(service, sc);
                    break;

                case 4:
                    buscarPorCiclo(service, sc);
                    break;

                case 5:
                    eliminarPorNombre(service, sc);
                    break;

                case 6:
                    modificarAlumnoPorNombre(service, sc);
                    break;

                case 7:
                    exportarAlumnos(sc, service);
                    break;

                case 8:
                    importarAlumnos(sc, service);
                    break;

                case 9:
                    mostrarEstadisticas(service);
                    break;

                case 10:
                    exportarPorCiclo(sc, service);
                    break;

                case 0:
                    System.out.println("¡Vuelva pronto!");
                    break;

                default:
                    System.out.println("Opcion no válida.\n");
                    break;
            }

        } while (opt != 0);

        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n===== GESTION DE ALUMNOS =====");
        System.out.println("1. Registrar alumno.");
        System.out.println("2. Mostrar alumnos.");
        System.out.println("3. Buscar alumnos.");
        System.out.println("4. Buscar alumnos por ciclo.");
        System.out.println("5. Eliminar alumno por nombre.");
        System.out.println("6. Modificar alumno.");
        System.out.println("7. Exportar alumnos a JSON.");
        System.out.println("8. Importar alumnos desde JSON.");
        System.out.println("9. Mostrar estadisticas.");
        System.out.println("10. Exportar alumnos por ciclo a JSON.");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opcion: ");
    }

    static void registrarAlumno(Scanner sc, AlumnoService service) {
        System.out.println("\n==== Registrar Alumno ====");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Ciclo: ");
        String ciclo = sc.nextLine();
        try {
            service.registrarAlumno(nombre, edad, ciclo);
            System.out.println("Alumno añadido correctamente.");
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void mostrarAlumnos(AlumnoService service) {
        System.out.println("\n==== Mostrar Alumnos ====");

        try {
            ArrayList<Alumno> alumnos = service.listarAlumnos();
            if (alumnos.isEmpty()) {
                System.out.println("No hay alumnos para mostrar.");
                return;
            }
            for (Alumno a : alumnos) {
                System.out.println(a);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void bucarAlumnos(AlumnoService service, Scanner sc) {
        System.out.println("\n==== Buscar Alumno ====");

        System.out.print("Introduzca el nombre que busca: ");
        String nombre = sc.nextLine();
        try {
            ArrayList<Alumno> encontrados = service.buscarPorNombre(nombre);
            if (encontrados.isEmpty()) {
                System.out.println("No se ha encontrado ningún alumno.");
                return;
            }
            System.out.println("\n===== RESULTADOS =====");
            for (Alumno a : encontrados) {
                System.out.println(a);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void buscarPorCiclo(AlumnoService service, Scanner sc) {
        System.out.println("\n==== Buscar Alumno Por Ciclo ====");
        System.out.print("¿Que ciclo desea buscar?: ");
        String ciclo = sc.nextLine();

        try {
            ArrayList<Alumno> encontrados = service.buscarPorCiclo(ciclo);
            if (encontrados.isEmpty()) {
                System.out.println("No se ha encontrado nigun alumno en ese ciclo.");
                return;
            }
            System.out.println("\n===== RESULTADOS =====");
            for (Alumno alumno : encontrados) {
                System.out.println(alumno);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void eliminarPorNombre(AlumnoService service, Scanner sc) {
        System.out.println("\n==== Eliminar Alumno ====");

        System.out.print("Introduzca el nombre del alumno a borrar: ");
        String nombre = sc.nextLine();
        try {
            boolean eliminado = service.eliminarAlumno(nombre);
            if (eliminado) {
                System.out.println("\nAlumno eliminado con éxito.");
            } else {
                System.out.println("\nNo se ha encontrado ningún alumno con ese nombre.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void modificarAlumnoPorNombre(AlumnoService service, Scanner sc) {
        System.out.println("\n==== Modificar Alumno ====");
        System.out.print("¿Que alumno desea modificar?: ");
        String nombreOG = sc.nextLine();

        try {
            System.out.print("Introduzca el nuevo nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Introduzca la edad nueva: ");
            int edad = Integer.parseInt(sc.nextLine());
            System.out.print("Introduzca el nuevo ciclo: ");
            String ciclo = sc.nextLine();

            boolean modificado = service.modificarAlumnoPorNombre(nombreOG, nombre, edad, ciclo);
            if (modificado) {
                System.out.println("Alumno modificado correctamente.");
            } else {
                System.out.println("No se ha encontrado ningún alumno con ese nombre.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        } catch (NumberFormatException e) {
            System.out.println("La edad debe ser un número válido.");
        }
    }

    static void exportarAlumnos(Scanner sc, AlumnoService service) {
        System.out.println("\n==== Exportar Alumnos a JSON ====");
        System.out.print("Introduce la ruta del archivo JSON: ");
        String rutaTexto = sc.nextLine();
        Path rutaJson = Path.of(rutaTexto);

        try {
            service.exportarAlumnos(rutaJson);
            System.out.println("Alumnos exportados correctamente.");
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void importarAlumnos(Scanner sc, AlumnoService service) {
        System.out.println("\n==== Importar Alumnos desde JSON ====");
        System.out.println("1. Añadir alumnos a los existentes.");
        System.out.println("2. Reemplazar todos los alumnos.");
        System.out.println("3. Cancelar.");
        System.out.print("Selecciona una opcion: ");

        int opcion;
        try {
            opcion = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Opcion no válida.");
            sc.nextLine();
            return;
        }

        if (opcion == 3) {
            System.out.println("Importación cancelada.");
            return;
        }

        if (opcion != 1 && opcion != 2) {
            System.out.println("Opcion no válida.");
            return;
        }

        System.out.print("Introduce la ruta del archivo JSON: ");
        String rutaTexto = sc.nextLine();
        Path rutaJson = Path.of(rutaTexto);

        try {
            if (opcion == 1) {
                service.importarAlumnos(rutaJson);
                System.out.println("Alumnos importados correctamente.");
            } else {
                System.out.println("ATENCION: se reemplazarán todos los alumnos existentes.");
                System.out.print("¿Deseas continuar? (S/N): ");
                String confirmacion = sc.nextLine();
                if (confirmacion.equalsIgnoreCase("S")) {
                    service.importarYReemplazarAlumnos(rutaJson);
                    System.out.println("Alumnos importados correctamente.");
                } else {
                    System.out.println("Importación cancelada.");
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void mostrarEstadisticas(AlumnoService service) {
        System.out.println("\n==== Estadisticas ====");
        try {
            String[] datos = service.obtenerEstadisticas();
            if (datos == null) {
                System.out.println("No hay alumnos registrados.");
                return;
            }
            System.out.println("Total de alumnos: " + datos[0]);
            System.out.println("Edad media: " + datos[1]);
            System.out.println("Alumno de mayor edad:\n" + datos[2]);
            System.out.println("Alumno de menor edad:\n" + datos[3]);
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }

    static void exportarPorCiclo(Scanner sc, AlumnoService service) {
        System.out.println("\n==== Exportar Alumnos por Ciclo ====");
        System.out.print("Introduce el ciclo formativo: ");
        String ciclo = sc.nextLine();
        System.out.print("Introduce la ruta del archivo JSON: ");
        String rutaTexto = sc.nextLine();
        Path rutaJson = Path.of(rutaTexto);

        try {
            boolean exportado = service.exportarPorCiclo(ciclo, rutaJson);
            if (exportado) {
                System.out.println("Alumnos exportados correctamente.");
            } else {
                System.out.println("No se encontraron alumnos en ese ciclo.");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e);
        }
    }
}