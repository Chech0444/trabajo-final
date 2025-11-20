import java.util.ArrayList;

class Curso {
    private String codigo;
    private String nombre;
    private int creditos;
    private int cupoMaximo;
    private int cupoActual = 0;

    private ArrayList<String> prerrequisitos = new ArrayList<>();
    private ArrayList<Horario> horarios = new ArrayList<>();

    private String salon;
    private String profesorAsignado;

    public Curso(String codigo, String nombre, int creditos, int cupoMaximo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.cupoMaximo = cupoMaximo;
    }

    public String getCodigo() { return codigo; }
    public ArrayList<String> getPrerrequisitos() { return prerrequisitos; }
    public ArrayList<Horario> getHorarios() { return horarios; }
    public int getCupoActual() { return cupoActual; }
    public int getCupoMaximo() { return cupoMaximo; }

    public void agregarPrerrequisito(String c) { prerrequisitos.add(c); }
    public void agregarHorario(Horario h) { horarios.add(h); }
    public boolean hayCupo() { return cupoActual < cupoMaximo; }

    public boolean incrementarCupo() {
        if (hayCupo()) { cupoActual++; return true; }
        return false;
    }

    public boolean decrementarCupo() {
        if (cupoActual > 0) { cupoActual--; return true; }
        return false;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (Cupo " + cupoActual + "/" + cupoMaximo + ")";
    }
}
