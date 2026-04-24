package org.example.examen2bredes.model;

public class Empleado {

    private String nombre;
    private double salarioBase;
    private int antiguedad;

    public Empleado(String nombre, double salarioBase, int antiguedad) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.antiguedad = antiguedad;
    }

    public double calcularSalario() {
        return salarioBase + (antiguedad * 100);
    }

    public double aplicarSalarioMinimo(double salario) {
        if (salario < 7000) {
            return salario = 7000;
        }
        return salario;
    }
        public void setSalarioBase(double salarioBase){
            this.salarioBase = salarioBase;
        }
        public void setNombre(String nombre){
            this.nombre = nombre;
        }
        public void setAntiguedad(int antiguedad){
            this.antiguedad = antiguedad;
        }
        public String getNombre() {
            return nombre;
        }
        public double getSalarioBase() {
            return salarioBase;
        }
        public int getAntiguedad() {
            return antiguedad;
        }
    }
