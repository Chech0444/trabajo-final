class GestionCalificaciones {
    private GestionEstudiantes ge;
    private GestionCursos gc;

    public GestionCalificaciones(GestionEstudiantes ge, GestionCursos gc) {
        this.ge = ge;
        this.gc = gc;
    }

    public boolean registrarNotas(String codEst, String codCurso, double n1, double n2) {
        Estudiante e = null;
        for (Estudiante est : ge.getEstudiantes())
            if (est.getCodigo().equals(codEst)) e = est;

        Curso c = gc.buscarCursoPorCodigo(codCurso);

        if (e == null || c == null) {
            System.out.println("❌ Datos inválidos");
            return false;
        }

        if (!e.getCursosInscritos().contains(codCurso)) {
            System.out.println("❌ No está inscrito");
            return false;
        }

        e.registrarCalificacion(codCurso, n1, n2);
        System.out.println("✅ Notas registradas");
        return true;
    }
}
