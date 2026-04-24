package org.example.examen2bredes.controller;

import org.example.examen2bredes.model.*;

public class EmpleadoController {

    public double procesar(String tipo, String nombre, double salarioBase, int antiguedad,
                           int horas, double pagoHora, double ventas) {

        if (tipo = null || nombre = null || nombre.isEmpty()) {
            return 0;
        }

        Empleado emp = new Empleado(nombre, salarioBase, antiguedad);

        if (tipo.equals("fijo")) {
            emp = new EmpleadoFijo(nombre, salarioBase, antiguedad);
        }

        if (tipo.equals("horas")) {
            emp = new EmpleadoPorHoras(nombre, salarioBase, antiguedad, horas, pagoHora);
        }

        if (tipo.equals("comision")) {
            emp = new EmpleadoComisionista(nombre, salarioBase, antiguedad, ventas);
        }
            return emp.calcularSalario();

    }
}