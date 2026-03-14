package actividad2.compuworkedbc;

import java.util.ArrayList;
import java.util.List;

public class Departamento {

    private int id;
    private String nombre;
    private String descripcion;
    private String responsable;
    private List<Empleado> empleados;

    public Departamento(int id, String nombre, String descripcion, String responsable) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.responsable = responsable;
        this.empleados = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getResponsable() { return responsable; }
    public List<Empleado> getEmpleados() { return empleados; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
        e.setDepartamento(this);
    }

    public void quitarEmpleado(Empleado e) {
        empleados.remove(e);
        e.setDepartamento(null);
    }

    public List<Empleado> listarEmpleados() {
        return empleados;
    }
}