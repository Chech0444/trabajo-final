import java.util.ArrayList;
import java.util.HashMap;

class GestionInscripciones {
    private GestionEstudiantes gestionEstudiantes;
    private GestionCursos gestionCursos;
    private HashMap<String, ArrayList<String>> listaEspera = new HashMap<>();

    public GestionInscripciones(GestionEstudiantes ge, GestionCursos gc) {
        this.gestionEstudiantes = ge;
        this.gestionCursos = gc;
    }

    public boolean inscribir(String codEst, String codCurso) {
        Estudiante est = buscar(codEst);
        Curso curso = gestionCursos.buscarCursoPorCodigo(codCurso);

        if (est == null || curso == null) {
            System.out.println("❌ Estudiante o curso inexistente");
            return false;
        }

        if (!cumplePrerrequisitos(est, curso)) {
            System.out.println("❌ No cumple prerrequisitos");
            return false;
        }

        if (curso.hayCupo()) {
            curso.incrementarCupo();
            est.inscribirCurso(codCurso);
            System.out.println("✅ Inscrito");
            return true;
        }

        listaEspera.putIfAbsent(codCurso, new ArrayList<>());
        listaEspera.get(codCurso).add(codEst);
        System.out.println("⚠️ Curso lleno, agregado a lista de espera");
        return true;
    }

    private Estudiante buscar(String cod) {
        for (Estudiante e : gestionEstudiantes.getEstudiantes())
            if (e.getCodigo().equals(cod))
                return e;
        return null;
    }

    private boolean cumplePrerrequisitos(Estudiante e, Curso c) {
        for (String req : c.getPrerrequisitos())
            if (!e.getCursosInscritos().contains(req))
                return false;
        return true;
    }
}
