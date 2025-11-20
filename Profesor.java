import java.util.ArrayList;

class Profesor extends Persona {
    private ArrayList<String> especialidades;
    private ArrayList<String> cursosAsignados;

    public Profesor(String codigo, String nombre, String email, ArrayList<String> especialidades) {
        super(codigo, nombre, email);
        this.especialidades = especialidades;
        this.cursosAsignados = new ArrayList<>();
    }

    public ArrayList<String> getEspecialidades() { return especialidades; }
    public ArrayList<String> getCursosAsignados() { return cursosAsignados; }

    public void agregarEspecialidad(String esp) {
        if (!especialidades.contains(esp)) especialidades.add(esp);
    }

    public void asignarCurso(String codigoCurso) {
        if (!cursosAsignados.contains(codigoCurso)) cursosAsignados.add(codigoCurso);
    }

    public int calcularCargaAcademica() { return cursosAsignados.size(); }

    @Override
    public String toString() {
        return "Profesor: " + super.toString() + " - Especialidades: " + String.join(", ", especialidades);
    }
}
