package org.example.objetos;

public class Empleado extends Persona {

    private Integer idEmpleado;

    private String cargo;

    private String fechaContratacion;

    private Double salario;

    private String horario;

    private String areaTrabajo;

    private Boolean activo;

    private String supervisor;

    private String tipoContrato;

    private String turno;

    public Empleado() {
        super();
    }

    public Empleado(String nombre, String apellido, String documento, String telefono, String correo,
                    String direccion, String fechaNacimiento, String genero, String usuario, String contrasena,
                    Integer idEmpleado, String cargo, String fechaContratacion, Double salario, String horario,
                    String areaTrabajo, Boolean activo, String supervisor, String tipoContrato, String turno) {
        super(nombre, apellido, documento, telefono, correo, direccion, fechaNacimiento, genero, usuario, contrasena);
        this.idEmpleado = idEmpleado;
        this.cargo = cargo;
        this.fechaContratacion = fechaContratacion;
        this.salario = salario;
        this.horario = horario;
        this.areaTrabajo = areaTrabajo;
        this.activo = activo;
        this.supervisor = supervisor;
        this.tipoContrato = tipoContrato;
        this.turno = turno;
    }

    public Integer getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(Integer idEmpleado) { this.idEmpleado = idEmpleado; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(String fechaContratacion) { this.fechaContratacion = fechaContratacion; }

    public Double getSalario() { return salario; }
    public void setSalario(Double salario) { this.salario = salario; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public String getAreaTrabajo() { return areaTrabajo; }
    public void setAreaTrabajo(String areaTrabajo) { this.areaTrabajo = areaTrabajo; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public String getSupervisor() { return supervisor; }
    public void setSupervisor(String supervisor) { this.supervisor = supervisor; }

    public String getTipoContrato() { return tipoContrato; }
    public void setTipoContrato(String tipoContrato) { this.tipoContrato = tipoContrato; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    @Override
    public String toString() {
        return "Empleado{" +
                "idEmpleado=" + this.idEmpleado +
                ", cargo='" + this.cargo + '\'' +
                ", fechaContratacion='" + this.fechaContratacion + '\'' +
                ", salario=" + this.salario +
                ", horario='" + this.horario + '\'' +
                ", areaTrabajo='" + this.areaTrabajo + '\'' +
                ", activo=" + this.activo +
                ", supervisor='" + this.supervisor + '\'' +
                ", tipoContrato='" + this.tipoContrato + '\'' +
                ", turno='" + this.turno + '\'' +
                '}';
    }
}


