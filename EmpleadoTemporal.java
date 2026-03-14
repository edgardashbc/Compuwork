package actividad2.compuworkedbc;

import java.util.Date;

public class EmpleadoTemporal extends Empleado {

    private Date fechaFin;
    private double tarifaHora;
    private String agencia;

    public EmpleadoTemporal(int id, String nombre, String documento,
                            Date fechaIngreso, String correo, double salarioBase,
                            Date fechaFin, double tarifaHora, String agencia) {
        super(id, nombre, documento, fechaIngreso, correo, salarioBase);
        this.fechaFin = fechaFin;
        this.tarifaHora = tarifaHora;
        this.agencia = agencia;
    }

    public Date getFechaFin() { return fechaFin; }
    public double getTarifaHora() { return tarifaHora; }
    public String getAgencia() { return agencia; }

    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }
    public void setTarifaHora(double tarifaHora) { this.tarifaHora = tarifaHora; }
    public void setAgencia(String agencia) { this.agencia = agencia; }

    @Override
    public double calcularPago() {
        return tarifaHora * 160;
    }
}