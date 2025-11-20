import java.util.ArrayList;

class GestionCursos {
    private ArrayList<Curso> cursos = new ArrayList<>();

    public boolean crearCurso(String codigo, String nombre, int creditos, int cupoMaximo) {
        for (Curso c : cursos)
            if (c.getCodigo().equals(codigo)) {
                System.out.println("❌ Ya existe un curso con ese código");
                return false;
            }
        cursos.add(new Curso(codigo, nombre, creditos, cupoMaximo));
        System.out.println("✅ Curso creado");
        return true;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) if (c.getCodigo().equals(codigo)) return c;
        return null;
    }

    public boolean definirPrerrequisitos(String cod, ArrayList<String> prereqs) {
        Curso c = buscarCursoPorCodigo(cod);
        if (c == null) return false;
        for (String p : prereqs) c.agregarPrerrequisito(p.trim());
        return true;
    }

    public boolean programarHorario(String codCurso, ArrayList<Horario> horarios, String salon) {
        Curso c = buscarCursoPorCodigo(codCurso);
        if (c == null) return false;
        horarios.forEach(c::agregarHorario);
        return true;
    }

    public ArrayList<Curso> getCursos() { return cursos; }
}
