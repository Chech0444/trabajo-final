import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;

public class SistemaAcademico {

    // Gestión interna
    private GestionEstudiantes ge = new GestionEstudiantes();
    private GestionProfesores gp = new GestionProfesores();
    private GestionCursos gc = new GestionCursos();
    private GestionInscripciones gi = new GestionInscripciones(ge, gc);
    private GestionCalificaciones gcal = new GestionCalificaciones(ge, gc);

    private Scanner sc = new Scanner(System.in);

    // ============================================================
    // MÉTODO PRINCIPAL
    // ============================================================

    public static void main(String[] args) {
        new SistemaAcademico().ejecutar();
    }

    public void ejecutar() {
        int op;

        do {
            System.out.println("\n=== SISTEMA ACADÉMICO ===");
            System.out.println("1. Gestión de Estudiantes");
            System.out.println("2. Gestión de Profesores");
            System.out.println("3. Gestión de Cursos");
            System.out.println("4. Gestión de Inscripciones");
            System.out.println("5. Gestión de Calificaciones");
            System.out.println("6. Salir");
            System.out.println("7. Listar Estudiantes");
            System.out.println("8. Listar Profesores");
            System.out.println("9. Listar Cursos");
            System.out.print("Opción: ");

            try {
                op = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("❌ ERROR: Debe ingresar un número válido");
                sc.nextLine();
                op = 0;
            }

            switch (op) {
                case 1: menuEstudiantes(); break;
                case 2: menuProfesores(); break;
                case 3: menuCursos(); break;
                case 4: menuInscripciones(); break;
                case 5: menuCalificaciones(); break;
                case 6: System.out.println("👋 Saliendo..."); break;

                case 7:
                    System.out.println("\n=== LISTA DE ESTUDIANTES ===");
                    ge.getEstudiantes().forEach(System.out::println);
                    break;

                case 8:
                    System.out.println("\n=== LISTA DE PROFESORES ===");
                    gp.getProfesores().forEach(System.out::println);
                    break;

                case 9:
                    System.out.println("\n=== LISTA DE CURSOS ===");
                    gc.getCursos().forEach(System.out::println);
                    break;

                default:
                    System.out.println("❌ ERROR: Opción inválida");
            }

        } while (op != 6);
    }

    // ============================================================
    //               MENÚ ESTUDIANTES
    // ============================================================

    private boolean validarEmail(String email) {
        return Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", email);
    }

    private boolean validarCodigoEstudiante(String codigo) {
        return Pattern.matches("^\\d{7}$", codigo);
    }

    private boolean validarCodigoCurso(String codigo) {
        return Pattern.matches("^[A-Za-z0-9]{3,10}$", codigo);
    }

    private int leerEnteroSeguro(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int num = sc.nextInt();
                sc.nextLine();
                return num;
            } catch (Exception e) {
                System.out.println("❌ ERROR: Debe ingresar un número válido");
                sc.nextLine();
            }
        }
    }

    private double leerDoubleSeguro(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double num = sc.nextDouble();
                sc.nextLine();

                if (num < 0 || num > 5) {
                    System.out.println("❌ ERROR: Las notas deben estar entre 0 y 5");
                    continue;
                }
                return num;

            } catch (Exception e) {
                System.out.println("❌ ERROR: Debe ingresar un número válido");
                sc.nextLine();
            }
        }
    }

    private void menuEstudiantes() {
        System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");

        System.out.print("Código (7 dígitos): ");
        String cod = sc.nextLine();

        if (!validarCodigoEstudiante(cod)) {
            System.out.println("❌ ERROR RNF1: Código inválido (requiere 7 dígitos)");
            return;
        }

        System.out.print("Nombre: ");
        String nom = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();
        if (!validarEmail(email)) {
            System.out.println("❌ ERROR RNF1: Email con formato inválido");
            return;
        }

        System.out.print("Carrera: ");
        String car = sc.nextLine();

        ge.registrarEstudiante(cod, nom, email, car);
    }

    // ============================================================
    //               MENÚ PROFESORES
    // ============================================================

    private void menuProfesores() {
        System.out.println("\n--- REGISTRO DE PROFESOR ---");

        System.out.print("Código: ");
        String cod = sc.nextLine();

        if (!validarCodigoCurso(cod)) {
            System.out.println("❌ ERROR: Código inválido para profesor");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();
        if (!validarEmail(email)) {
            System.out.println("❌ ERROR: Email inválido");
            return;
        }

        System.out.print("Especialidades (coma): ");
        ArrayList<String> esp = new ArrayList<>(Arrays.asList(sc.nextLine().split(",")));

        gp.registrarProfesor(cod, nombre, email, esp);
    }

    // ============================================================
    //               MENÚ CURSOS
    // ============================================================

    private void menuCursos() {
        System.out.println("\n--- CREAR CURSO ---");

        System.out.print("Código del curso: ");
        String cod = sc.nextLine();

        if (!validarCodigoCurso(cod)) {
            System.out.println("❌ ERROR: Código de curso inválido");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        int creditos = leerEnteroSeguro("Créditos: ");
        if (creditos < 1 || creditos > 12) {
            System.out.println("❌ ERROR RNF1: Créditos fuera del rango 1–12");
            return;
        }

        int cupo = leerEnteroSeguro("Cupo máximo: ");
        if (cupo < 1) {
            System.out.println("❌ ERROR: El cupo debe ser mayor que 0");
            return;
        }

        gc.crearCurso(cod, nombre, creditos, cupo);
    }

    // ============================================================
    //               MENÚ INSCRIPCIONES
    // ============================================================

    private void menuInscripciones() {
        System.out.println("\n--- INSCRIPCIÓN ---");

        System.out.print("Código estudiante: ");
        String est = sc.nextLine();

        System.out.print("Código curso: ");
        String curso = sc.nextLine();

        gi.inscribir(est, curso);
    }

    // ============================================================
    //               MENÚ CALIFICACIONES
    // ============================================================

    private void menuCalificaciones() {
        System.out.println("\n--- REGISTRO DE NOTAS ---");

        System.out.print("Código estudiante: ");
        String est = sc.nextLine();

        System.out.print("Código curso: ");
        String curso = sc.nextLine();

        double n1 = leerDoubleSeguro("Nota 1 (0-5): ");
        double n2 = leerDoubleSeguro("Nota 2 (0-5): ");

        gcal.registrarNotas(est, curso, n1, n2);
    }
}
