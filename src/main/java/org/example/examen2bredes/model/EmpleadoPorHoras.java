package org.example.examen2bredes.model;

public class EmpleadoPorHoras extends Empleado {

    private int horas;
    private double pagoHora;

    public EmpleadoPorHoras(String nombre, double salarioBase, int antiguedad, int horas, double pagoHora) {
        super(nombre, salarioBase, antiguedad);
        this.horas = horas;
        this.pagoHora = pagoHora;
    }

    @Override
    public double calcularSalario() {
        double salario = horas * pagoHora;

        if (horas > 40) {
            salario = salario + ((horas - 40) * pagoHora);
        }

        return salario;
    }
}