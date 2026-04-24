package org.example.examen2bredes.model;

public class EmpleadoPorHoras extends Empleado {

    private int horas;
    private double pagoHora;

    public EmpleadoPorHoras(String nombre, double salarioBase, int antiguedad, int horas, double pagoHora) {
        super(nombre, salarioBase, antiguedad);
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    public double calcularSalario() {
        double salario = horas * pagoHora;

        if (horas > 40) {
            salario += (horas - 40) * pagoHora;
        }

        return aplicarSalarioMinimo(salario);
    }
}