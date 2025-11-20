
import java.util.ArrayList;

class Estudiante extends Persona {
    private String carrera;
    private ArrayList<String> cursosInscritos;
    private ArrayList<Calificacion> calificaciones;

    public Estudiante(String codigo, String nombre, String email, String carrera) {
        super(codigo, nombre, email);
        this.carrera = carrera;
        this.cursosInscritos = new ArrayList<>();
        this.calificaciones = new ArrayList<>();
    }

    public String getCarrera() { return carrera; }
    public ArrayList<String> getCursosInscritos() { return cursosInscritos; }
    public ArrayList<Calificacion> getCalificaciones() { return calificaciones; }

    public void setCarrera(String carrera) { this.carrera = carrera; }

    public void inscribirCurso(String codigoCurso) {
        if (!cursosInscritos.contains(codigoCurso)) {
            cursosInscritos.add(codigoCurso);
        }
    }

    public void retirarCurso(String codigoCurso) {
        cursosInscritos.remove(codigoCurso);
        calificaciones.removeIf(c -> c.getCodigoCurso().equals(codigoCurso));
    }

    public void registrarCalificacion(String codigoCurso, double n1, double n2) {
        for (Calificacion c : calificaciones) {
            if (c.getCodigoCurso().equals(codigoCurso)) {
                c.registrarNotas(n1, n2);
                return;
            }
        }
        Calificacion nueva = new Calificacion(codigoCurso);
        nueva.registrarNotas(n1, n2);
        calificaciones.add(nueva);
    }

    @Override
    public String toString() {
        return "Estudiante: " + super.toString() + " - Carrera: " + carrera + " - Inscritos: " + cursosInscritos;
    }
}
