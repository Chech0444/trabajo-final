import java.util.ArrayList;

class GestionProfesores {
    private ArrayList<Profesor> profesores = new ArrayList<>();

    public boolean registrarProfesor(String codigo, String nombre, String email, ArrayList<String> especialidades) {
        for (Profesor p : profesores)
            if (p.getCodigo().equals(codigo)) {
                System.out.println("❌ Código ya registrado");
                return false;
            }
        profesores.add(new Profesor(codigo, nombre, email, especialidades));
        System.out.println("✅ Profesor registrado");
        return true;
    }

    public Profesor buscar(String codigo) {
        for (Profesor p : profesores) if (p.getCodigo().equals(codigo)) return p;
        return null;
    }

    public boolean asignarCursoProfesor(String codigoProf, String codigoCurso) {
        Profesor p = buscar(codigoProf);
        if (p == null) {
            System.out.println("❌ Profesor no existe");
            return false;
        }
        p.asignarCurso(codigoCurso);
        System.out.println("✅ Curso asignado");
        return true;
    }

    public ArrayList<Profesor> getProfesores() { return profesores; }
}
