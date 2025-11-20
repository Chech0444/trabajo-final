class Calificacion {
    private String codigoCurso;
    private Double notaParcial1 = null;
    private Double notaParcial2 = null;
    private Double notaFinal = null;

    public Calificacion(String codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public String getCodigoCurso() { return codigoCurso; }

    public void registrarNotas(double n1, double n2) {
        this.notaParcial1 = n1;
        this.notaParcial2 = n2;
        this.notaFinal = (n1 + n2) / 2.0;
    }

    public Double getNotaFinal() { return notaFinal; }

    public String estado() {
        if (notaFinal == null) return "SIN NOTAS";
        return notaFinal >= 3.0 ? "APROBADO" : "REPROBADO";
    }

    @Override
    public String toString() {
        if (notaFinal == null) return codigoCurso + " - Sin notas";
        return String.format("%s - Parciales: %.2f, %.2f - Final: %.2f - %s",
                codigoCurso, notaParcial1, notaParcial2, notaFinal, estado());
    }
}
