package com.figuras;

public class Main {
    public static void main(String[] args) {
        Circulo circulo1 = new Circulo(2,3,5);
        circulo1.imprimir();
        Pendiente pendiente1 = new Pendiente(1, 2, 3, 6);
        double pendienteTotal1 = pendiente1.calcPendiente();
        pendiente1.impr();
        pendiente1.imprimirPendiente(pendienteTotal1);
        //los atributos están organizados        por x1,y1,x2,y2,x3,y3
        Poligono poligono1 = new Poligono(1,2,3,6,7,9);
        poligono1.imprimirPoligono();
        // creo el punto
        Punto punto1 = new Punto(1,2);
        System.out.println("");
        // lo agrego al arraylist
        poligono1.agregarPunto(punto1);
        poligono1.imprimirPoligono();
    }
}