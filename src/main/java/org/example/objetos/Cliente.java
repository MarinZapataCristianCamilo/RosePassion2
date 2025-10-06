package org.example.objetos;

public class Cliente extends Persona {

    private Integer idCliente;

    private String tipoCliente;

    private String fechaRegistro;

    private Integer comprasRealizadas;

    private Double gastoTotal;

    private String ciudad;

    private String metodoPago;

    private String estado;

    private String medioContacto;

    private Boolean recurrente;

    public Cliente() {
        super();
    }

    public Cliente(String nombre, String apellido, String documento, String telefono, String correo,
                   String direccion, String fechaNacimiento, String genero, String usuario, String contrasena,
                   Integer idCliente, String tipoCliente, String fechaRegistro, Integer comprasRealizadas,
                   Double gastoTotal, String ciudad, String metodoPago, String estado, String medioContacto, Boolean recurrente) {
        super(nombre, apellido, documento, telefono, correo, direccion, fechaNacimiento, genero, usuario, contrasena);
        this.idCliente = idCliente;
        this.tipoCliente = tipoCliente;
        this.fechaRegistro = fechaRegistro;
        this.comprasRealizadas = comprasRealizadas;
        this.gastoTotal = gastoTotal;
        this.ciudad = ciudad;
        this.metodoPago = metodoPago;
        this.estado = estado;
        this.medioContacto = medioContacto;
        this.recurrente = recurrente;
    }

    public Integer getIdCliente() { return idCliente; }
    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

    public String getTipoCliente() { return tipoCliente; }
    public void setTipoCliente(String tipoCliente) { this.tipoCliente = tipoCliente; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public Integer getComprasRealizadas() { return comprasRealizadas; }
    public void setComprasRealizadas(Integer comprasRealizadas) { this.comprasRealizadas = comprasRealizadas; }

    public Double getGastoTotal() { return gastoTotal; }
    public void setGastoTotal(Double gastoTotal) { this.gastoTotal = gastoTotal; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getMedioContacto() { return medioContacto; }
    public void setMedioContacto(String medioContacto) { this.medioContacto = medioContacto; }

    public Boolean getRecurrente() { return recurrente; }
    public void setRecurrente(Boolean recurrente) { this.recurrente = recurrente; }

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + this.idCliente +
                ", tipoCliente='" + this.tipoCliente + '\'' +
                ", fechaRegistro='" + this.fechaRegistro + '\'' +
                ", comprasRealizadas=" + this.comprasRealizadas +
                ", gastoTotal=" + this.gastoTotal +
                ", ciudad='" + this.ciudad + '\'' +
                ", metodoPago='" + this.metodoPago + '\'' +
                ", estado='" + this.estado + '\'' +
                ", medioContacto='" + this.medioContacto + '\'' +
                ", recurrente=" + this.recurrente +
                '}';
    }

}


