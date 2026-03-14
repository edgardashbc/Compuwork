package actividad2.compuworkedbc;

import java.util.Date;

public class CompuworkEDBC {

    public static void main(String[] args) {

        System.out.println("=== Sistema CompuWork ===\n");

        // Crear roles
        Rol rolAdmin = new Rol("Administrador");
        rolAdmin.agregarPermiso("GESTIONAR_EMPLEADOS");
        rolAdmin.agregarPermiso("VER_REPORTES");

        Rol rolEmpleado = new Rol("Empleado");
        rolEmpleado.agregarPermiso("VER_MI_REPORTE");

        System.out.println("Rol 1: " + rolAdmin.getNombre());
        System.out.println("Rol 2: " + rolEmpleado.getNombre());
        System.out.println("Permisos admin: " + rolAdmin.getPermisos());
        System.out.println("Tiene permiso VER_REPORTES: " + rolAdmin.validarPermiso("VER_REPORTES"));
        System.out.println("Tiene permiso ELIMINAR: " + rolAdmin.validarPermiso("ELIMINAR"));

        // Crear usuario
        Usuario usuario1 = new Usuario("edgar123", "clave2026", rolAdmin);
        System.out.println("\nUsuario creado: " + usuario1.getUsuario());
        System.out.println("Rol del usuario: " + usuario1.getRol().getNombre());

        boolean sesion = usuario1.iniciarSesion("edgar123", "clave2026");
        System.out.println("Inicio de sesion: " + sesion);

        boolean cambio = usuario1.cambiarClave("clave2026", "nuevaClave123");
        System.out.println("Cambio de clave: " + cambio);

        // Crear departamentos
        Departamento depTI = new Departamento(1, "Tecnologia", "Area de sistemas", "Carlos Gomez");
        Departamento depRRHH = new Departamento(2, "Recursos Humanos", "Gestion de personal", "Ana Martinez");

        System.out.println("\nDepartamento 1 - ID: " + depTI.getId() + " | Nombre: " + depTI.getNombre());
        System.out.println("Departamento 2 - ID: " + depRRHH.getId() + " | Nombre: " + depRRHH.getNombre());
        System.out.println("Responsable TI: " + depTI.getResponsable());
        System.out.println("Descripcion RRHH: " + depRRHH.getDescripcion());

        // Crear empleados
        EmpleadoPermanente emp1 = new EmpleadoPermanente(
                1, "Laura Perez", "1234567890",
                new Date(), "laura@compuwork.com", 3500000,
                "Indefinido", "Seguro medico", 6000000
        );

        EmpleadoTemporal emp2 = new EmpleadoTemporal(
                2, "Juan Torres", "9876543210",
                new Date(), "juan@agencia.com", 0,
                new Date(), 25000, "TalentSoft"
        );

        System.out.println("\nEmpleado 1: " + emp1.getNombre());
        System.out.println("Documento: " + emp1.getDocumento());
        System.out.println("Correo: " + emp1.getCorreo());
        System.out.println("Salario base: $" + emp1.getSalarioBase());
        System.out.println("Tipo contrato: " + emp1.getTipoContrato());
        System.out.println("Beneficios: " + emp1.getBeneficios());
        System.out.println("Bono anual: $" + emp1.getBonoAnual());
        System.out.println("Pago mensual Laura: $" + emp1.calcularPago());

        System.out.println("\nEmpleado 2: " + emp2.getNombre());
        System.out.println("Documento: " + emp2.getDocumento());
        System.out.println("Agencia: " + emp2.getAgencia());
        System.out.println("Tarifa hora: $" + emp2.getTarifaHora());
        System.out.println("Fecha fin contrato: " + emp2.getFechaFin());
        System.out.println("Pago mensual Juan: $" + emp2.calcularPago());

        // Actualizar datos de empleado
        emp1.actualizarDatos("Laura Perez Garcia", "laura.garcia@compuwork.com", 3800000);
        System.out.println("\nDatos actualizados:");
        System.out.println("Nombre: " + emp1.getNombre());
        System.out.println("Correo: " + emp1.getCorreo());
        System.out.println("Nuevo salario: $" + emp1.getSalarioBase());

        // Asignar empleados a departamentos
        depTI.agregarEmpleado(emp1);
        depRRHH.agregarEmpleado(emp2);

        System.out.println("\nEmpleados en TI: " + depTI.listarEmpleados().size());
        System.out.println("Empleados en RRHH: " + depRRHH.listarEmpleados().size());

        // Mover empleado de departamento
        emp1.cambiarDepartamento(depRRHH);
        depTI.quitarEmpleado(emp1);
        depRRHH.agregarEmpleado(emp1);

        System.out.println("\nLaura movida a RRHH.");
        System.out.println("Departamento actual de Laura: " + emp1.getDepartamento().getNombre());
        System.out.println("Empleados en TI: " + depTI.listarEmpleados().size());
        System.out.println("Empleados en RRHH: " + depRRHH.listarEmpleados().size());

        // Crear reporte de desempeno
        ReporteDesempenio reporte = new ReporteDesempenio(
                1, "Febrero 2026", new Date(), "Pendiente", emp1
        );

        Metrica m1 = new Metrica("Puntualidad", 0.30, 90);
        Metrica m2 = new Metrica("Calidad", 0.40, 85);
        Metrica m3 = new Metrica("Trabajo en equipo", 0.30, 92);

        reporte.agregarMetrica(m1);
        reporte.agregarMetrica(m2);
        reporte.agregarMetrica(m3);

        emp1.agregarReporte(reporte);

        System.out.println("\nID reporte: " + reporte.getId());
        System.out.println("Periodo: " + reporte.getPeriodo());
        System.out.println("Fecha creacion: " + reporte.getFechaCreacion());
        System.out.println("Empleado: " + reporte.getEmpleado().getNombre());
        System.out.println("Metricas registradas: " + reporte.getMetricas().size());
        System.out.println("Puntaje: " + reporte.calcularPuntaje());
        System.out.println("Comentario: " + reporte.generarComentario());
        System.out.println("Comentario manual: " + reporte.getComentarios());

        //  Ver reportes del empleado
        System.out.println("\nReportes de " + emp1.getNombre() + ": " + emp1.verReportes().size());

        //  Exportar reporte
        System.out.println("\nExportacion TXT:");
        System.out.println(reporte.exportar("TXT"));

        System.out.println("\n=== Fin del sistema :) ===");
    }
}