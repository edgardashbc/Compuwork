package actividad2.compuworkedbc;

public class Usuario {

    private String usuario;
    private String contrasenaProtegida;
    private Rol rol;

    public Usuario(String usuario, String contrasenaProtegida, Rol rol) {
        this.usuario = usuario;
        this.contrasenaProtegida = contrasenaProtegida;
        this.rol = rol;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContrasenaProtegida() {
        return contrasenaProtegida;
    }

    public Rol getRol() {
        return rol;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public void setContrasenaProtegida(String contrasenaProtegida) {
        this.contrasenaProtegida = contrasenaProtegida;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public boolean iniciarSesion(String usuario, String contrasena) {
        return this.usuario.equals(usuario) && this.contrasenaProtegida.equals(contrasena);
    }

    public boolean cambiarClave(String contrasenaActual, String nuevaContrasena) {
        if (this.contrasenaProtegida.equals(contrasenaActual)) {
            this.contrasenaProtegida = nuevaContrasena;
            return true;
        }
        return false;
    }
}