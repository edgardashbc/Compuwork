package actividad2.compuworkedbc;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Empleado {

    private int id;
    private String nombre;
    private String documento;
    private Date fechaIngreso;
    private String correo;
    private double salarioBase;
    private Departamento departamento;
    private List<ReporteDesempenio> reportes;

    public Empleado(int id, String nombre, String documento,
                    Date fechaIngreso, String correo, double salarioBase) {
        this.id = id;
        this.nombre = nombre;
        this.documento = documento;
        this.fechaIngreso = fechaIngreso;
        this.correo = correo;
        this.salarioBase = salarioBase;
        this.departamento = null;
        this.reportes = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDocumento() { return documento; }
    public Date getFechaIngreso() { return fechaIngreso; }
    public String getCorreo() { return correo; }
    public double getSalarioBase() { return salarioBase; }
    public Departamento getDepartamento() { return departamento; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDocumento(String documento) { this.documento = documento; }
    public void setFechaIngreso(Date fechaIngreso) { this.fechaIngreso = fechaIngreso; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }

    public void actualizarDatos(String nombre, String correo, double salarioBase) {
        this.nombre = nombre;
        this.correo = correo;
        this.salarioBase = salarioBase;
    }

    public void cambiarDepartamento(Departamento dep) {
        this.departamento = dep;
    }

    public List<ReporteDesempenio> verReportes() {
        return reportes;
    }

    public void agregarReporte(ReporteDesempenio reporte) {
        reportes.add(reporte);
    }

    public abstract double calcularPago();
}