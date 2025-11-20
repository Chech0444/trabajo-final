import java.util.ArrayList;
import java.util.Collections;

class GestionEstudiantes {
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public ArrayList<Estudiante> getEstudiantes() { return estudiantes; }

    public boolean registrarEstudiante(String codigo, String nombre, String email, String carrera) {
        if (!codigo.matches("^\\d{7}$")) {
            System.out.println("❌ Código inválido");
            return false;
        }
        for (Estudiante e : estudiantes)
            if (e.getCodigo().equals(codigo)) {
                System.out.println("❌ Ya existe un estudiante con ese código");
                return false;
            }

        estudiantes.add(new Estudiante(codigo, nombre, email, carrera));
        System.out.println("✅ Estudiante registrado");
        return true;
    }

    public ArrayList<Estudiante> buscarEstudiantes(String criterio, String valor) {
        ArrayList<Estudiante> res = new ArrayList<>();
        valor = valor.toLowerCase();
        for (Estudiante e : estudiantes) {
            if (criterio.equals("codigo") && e.getCodigo().contains(valor)) res.add(e);
            if (criterio.equals("nombre") && e.getNombre().toLowerCase().contains(valor)) res.add(e);
            if (criterio.equals("carrera") && e.getCarrera().toLowerCase().contains(valor)) res.add(e);
        }
        return res;
    }

    public void listarEstudiantes(String criterio) {
        ArrayList<Estudiante> copia = new ArrayList<>(estudiantes);
        if (criterio.equals("codigo")) copia.sort((a,b)->a.getCodigo().compareTo(b.getCodigo()));
        if (criterio.equals("nombre")) copia.sort((a,b)->a.getNombre().compareTo(b.getNombre()));
        if (criterio.equals("carrera")) copia.sort((a,b)->a.getCarrera().compareTo(b.getCarrera()));
        copia.forEach(System.out::println);
    }
}
