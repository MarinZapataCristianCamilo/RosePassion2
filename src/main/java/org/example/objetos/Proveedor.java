package org.example.objetos;

public class Proveedor {

    private Integer idProveedor;
    private String nombreEmpresa;
    private String nit;
    private String telefono;
    private String correo;
    private String direccion;
    private String pais;
    private String representante;
    private String categoriaProducto;
    private Boolean activo;

    public Proveedor() {}

    public Proveedor(Integer idProveedor, String nombreEmpresa, String nit, String telefono, String correo,
                     String direccion, String pais, String representante, String categoriaProducto, Boolean activo) {
        this.idProveedor = idProveedor;
        this.nombreEmpresa = nombreEmpresa;
        this.nit = nit;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.pais = pais;
        this.representante = representante;
        this.categoriaProducto = categoriaProducto;
        this.activo = activo;
    }

    public Integer getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Integer idProveedor) { this.idProveedor = idProveedor; }

    public String getNombreEmpresa() { return nombreEmpresa; }
    public void setNombreEmpresa(String nombreEmpresa) { this.nombreEmpresa = nombreEmpresa; }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public String getRepresentante() { return representante; }
    public void setRepresentante(String representante) { this.representante = representante; }

    public String getCategoriaProducto() { return categoriaProducto; }
    public void setCategoriaProducto(String categoriaProducto) { this.categoriaProducto = categoriaProducto; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "Proveedor{" +
                "idProveedor=" + this.idProveedor +
                ", nombreEmpresa='" + this.nombreEmpresa + '\'' +
                ", nit='" + this.nit + '\'' +
                ", telefono='" + this.telefono + '\'' +
                ", correo='" + this.correo + '\'' +
                ", direccion='" + this.direccion + '\'' +
                ", pais='" + this.pais + '\'' +
                ", representante='" + this.representante + '\'' +
                ", categoriaProducto='" + this.categoriaProducto + '\'' +
                ", activo=" + this.activo +
                '}';
    }
}


