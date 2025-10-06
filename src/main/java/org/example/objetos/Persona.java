package org.example.objetos;

public class Persona {

    private String nombre;

    private String apellido;

    private String documento;

    private String telefono;

    private String correo;

    private String direccion;

    private String fechaNacimiento;

    private String genero;

    private String usuario;

    private String contrasena;

    public Persona() {}

    public Persona(String nombre, String apellido, String documento, String telefono, String correo,
                   String direccion, String fechaNacimiento, String genero, String usuario, String contrasena) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    // 🔹 Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    // 🧾 toString()
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + this.nombre + '\'' +
                ", apellido='" + this.apellido + '\'' +
                ", documento='" + this.documento + '\'' +
                ", telefono='" + this.telefono + '\'' +
                ", correo='" + this.correo + '\'' +
                ", direccion='" + this.direccion + '\'' +
                ", fechaNacimiento='" + this.fechaNacimiento + '\'' +
                ", genero='" + this.genero + '\'' +
                ", usuario='" + this.usuario + '\'' +
                ", contrasena='" + this.contrasena + '\'' +
                '}';
    }
}

