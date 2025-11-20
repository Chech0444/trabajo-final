import java.time.LocalDate;

class Persona {
    protected String codigo;
    protected String nombre;
    protected String email;
    protected LocalDate fechaRegistro;

    public Persona(String codigo, String nombre, String email) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.email = email;
        this.fechaRegistro = LocalDate.now();
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
