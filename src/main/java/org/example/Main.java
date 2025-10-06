package org.example;


import org.example.objetos.Cliente;
import org.example.objetos.Empleado;
import org.example.objetos.Producto;
import org.example.objetos.Proveedor;

public class Main {
    public static void main(String[] args) {

        Cliente objetoCliente = new Cliente("Ana", "Gómez", "12345678", "3201234567", "ana@gmail.com",
                "Calle 10 #5-20", "1995-05-12", "Femenino", "anag", "1234",
                1, "VIP", "2024-06-10", 12, 2500000.0, "Bogotá", "Tarjeta", "Activo", "Correo", true);

        Empleado objetoEmpleado = new Empleado("Carlos", "Ruiz", "87654321", "3109876543", "carlos@rosepassion.com",
                "Cra 8 #20-33", "1990-09-22", "Masculino", "carlosr", "5678",
                101, "Vendedor", "2023-01-15", 1800000.0, "8am-5pm", "Ventas", true, "Laura", "Fijo", "Diurno");

        Proveedor objetoProveedor = new Proveedor(201, "Perfumes Deluxe", "900123456", "6041234567",
                "contacto@deluxe.com", "Av. Industrial 25", "Colombia", "Marta Pérez", "Fragancias", true);

        Producto objetoProducto = new Producto(301, "Chanel N°5", "Chanel", "Perfume", 550000.0, 20,
                "Aroma floral clásico", "2024-08-20", true, objetoProveedor.getIdProveedor());



        System.out.println("----------------------------------");

        System.out.println(objetoCliente);
        System.out.println("----------------------------------");

        System.out.println("----------------------------------");
        System.out.println(objetoProducto);
        System.out.println("----------------------------------");

        System.out.println("----------------------------------");
        System.out.println(objetoEmpleado);
        System.out.println("----------------------------------");

        System.out.println("----------------------------------");
        System.out.println(objetoProveedor);
        System.out.println("----------------------------------");

    }
}
