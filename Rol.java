package actividad2.compuworkedbc;

import java.util.ArrayList;
import java.util.List;

public class Rol {

    private String nombre;
    private List<String> permisos;

    public Rol(String nombre) {
        this.nombre = nombre;
        this.permisos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<String> getPermisos() {
        return permisos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPermisos(List<String> permisos) {
        this.permisos = permisos;
    }

    public boolean validarPermiso(String p) {
        return permisos.contains(p);
    }

    public void agregarPermiso(String permiso) {
        permisos.add(permiso);
    }
}