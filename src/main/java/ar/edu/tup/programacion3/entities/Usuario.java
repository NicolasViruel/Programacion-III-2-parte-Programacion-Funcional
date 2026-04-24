package ar.edu.tup.programacion3.entities;

import ar.edu.tup.programacion3.enums.Rol;

import java.util.Objects;

public class Usuario extends Base {

    private String nombre;
    private String apellido;
    private String mail;
    private String celular;
    /** contraseña sin tilde. */
    private String contrasena;
    private Rol rol;

    public Usuario() {
        super();
    }

    public Usuario(Long id, String nombre, String apellido, String mail, String celular, String contrasena, Rol rol) {
        super(id, false, null);
        this.nombre = nombre;
        this.apellido = apellido;
        this.mail = mail;
        this.celular = celular;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombreCompleto='" + getNombreCompleto() + "', mail='" + mail + "', rol=" + rol + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        Usuario usuario = (Usuario) o;
        return Objects.equals(nombre, usuario.nombre)
                && Objects.equals(apellido, usuario.apellido)
                && Objects.equals(mail, usuario.mail)
                && Objects.equals(celular, usuario.celular)
                && Objects.equals(contrasena, usuario.contrasena)
                && rol == usuario.rol;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nombre, apellido, mail, celular, contrasena, rol);
    }
}
