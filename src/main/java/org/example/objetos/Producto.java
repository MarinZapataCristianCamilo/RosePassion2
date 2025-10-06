package org.example.objetos;

public class Producto {

    private Integer idProducto;

    private String nombre;

    private String marca;

    private String categoria;

    private Double precio;

    private Integer stock;

    private String descripcion;

    private String fechaIngreso;

    private Boolean disponible;

    private Integer idProveedor;

    public Producto() {}

    public Producto(Integer idProducto, String nombre, String marca, String categoria, Double precio, Integer stock,
                    String descripcion, String fechaIngreso, Boolean disponible, Integer idProveedor) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
        this.fechaIngreso = fechaIngreso;
        this.disponible = disponible;
        this.idProveedor = idProveedor;
    }

    public Integer getIdProducto() { return idProducto; }
    public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(String fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }

    public Integer getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Integer idProveedor) { this.idProveedor = idProveedor; }

    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + this.idProducto +
                ", nombre='" + this.nombre + '\'' +
                ", marca='" + this.marca + '\'' +
                ", categoria='" + this.categoria + '\'' +
                ", precio=" + this.precio +
                ", stock=" + this.stock +
                ", descripcion='" + this.descripcion + '\'' +
                ", fechaIngreso='" + this.fechaIngreso + '\'' +
                ", disponible=" + this.disponible +
                ", idProveedor=" + this.idProveedor +
                '}';
    }
}

