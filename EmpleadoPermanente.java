package actividad2.compuworkedbc;

import java.util.Date;

public class EmpleadoPermanente extends Empleado {

    private String tipoContrato;
    private String beneficios;
    private double bonoAnual;

    public EmpleadoPermanente(int id, String nombre, String documento,
                              Date fechaIngreso, String correo, double salarioBase,
                              String tipoContrato, String beneficios, double bonoAnual) {
        super(id, nombre, documento, fechaIngreso, correo, salarioBase);
        this.tipoContrato = tipoContrato;
        this.beneficios = beneficios;
        this.bonoAnual = bonoAnual;
    }

    public String getTipoContrato() { return tipoContrato; }
    public String getBeneficios() { return beneficios; }
    public double getBonoAnual() { return bonoAnual; }

    public void setTipoContrato(String tipoContrato) { this.tipoContrato = tipoContrato; }
    public void setBeneficios(String beneficios) { this.beneficios = beneficios; }
    public void setBonoAnual(double bonoAnual) { this.bonoAnual = bonoAnual; }

    @Override
    public double calcularPago() {
        return getSalarioBase() + (bonoAnual / 12);
    }
}