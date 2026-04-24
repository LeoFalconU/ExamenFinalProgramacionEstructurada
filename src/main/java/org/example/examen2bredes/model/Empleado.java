package org.example.examen2bredes.model

public class Empleado {

    private String nombre
    private double salarioBase;
    private int antiguedad;

    public Empleado(String nombre, double salarioBase int antiguedad) {
        this.nombre = nombre
        this.salarioBase = salarioBase;
        this.antiguedad = antiguedad;
    }

    public double calcularSalario() {
        return salarioBase + (antiguedad * 100)
    }

    public double aplicarSalarioMinimo(double salario) {
        if (salario < 7000) {
            return salario;

            return 7000;
        }

        public double getSalarioBase() {
            return salarioBase
        }

        public int getAntiguedad() {
            return antiguedad;
        }
    }