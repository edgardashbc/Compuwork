package actividad2.compuworkedbc;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ReporteDesempenio {

    private int id;
    private String periodo;
    private Date fechaCreacion;
    private double puntaje;
    private String comentarios;
    private Empleado empleado;
    private List<Metrica> metricas;

    public ReporteDesempenio(int id, String periodo, Date fechaCreacion,
                             String comentarios, Empleado empleado) {
        this.id = id;
        this.periodo = periodo;
        this.fechaCreacion = fechaCreacion;
        this.comentarios = comentarios;
        this.empleado = empleado;
        this.metricas = new ArrayList<>();
        this.puntaje = 0;
    }

    public int getId() { return id; }
    public String getPeriodo() { return periodo; }
    public Date getFechaCreacion() { return fechaCreacion; }
    public double getPuntaje() { return puntaje; }
    public String getComentarios() { return comentarios; }
    public Empleado getEmpleado() { return empleado; }
    public List<Metrica> getMetricas() { return metricas; }

    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public void setComentarios(String comentarios) { this.comentarios = comentarios; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }

    public void agregarMetrica(Metrica m) {
        metricas.add(m);
        this.puntaje = calcularPuntaje();
    }

    public double calcularPuntaje() {
        double total = 0;
        for (Metrica m : metricas) {
            total += m.puntajeParcial();
        }
        return total;
    }

    public String generarComentario() {
        if (puntaje >= 90) {
            return "Desempeno excelente";
        } else if (puntaje >= 75) {
            return "Buen desempeno general";
        } else if (puntaje >= 60) {
            return "Desempeno aceptable";
        } else {
            return "Desempeno deficiente";
        }
    }

    public String exportar(String formato) {
        if (formato.equalsIgnoreCase("TXT")) {
            return "Reporte: " + periodo +
                   " | Empleado: " + empleado.getNombre() +
                   " | Puntaje: " + puntaje +
                   " | Comentario: " + generarComentario();
        } else {
            return "Formato no soportado";
        }
    }
}