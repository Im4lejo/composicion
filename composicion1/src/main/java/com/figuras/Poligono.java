package com.figuras;
import java.util.ArrayList;
public class Poligono {
    protected ArrayList <Punto> puntos = new ArrayList<>();
    Punto a;
    Punto b;
    Punto c;
    public Poligono (double x1, double y1,double x2, double y2,double x3, double y3){
        a = new Punto(x1,y1);    
        b = new Punto(x2, y2);
        c = new Punto(x3, y3);
        puntos.add(a);
        puntos.add(b);
        puntos.add(c);
    }
    public void imprimirPoligono (){
        for (int i = 0; i < puntos.size(); i++) {
            Punto p = puntos.get(i);
            System.out.println(i+1 + ". " + "(" + p.getX() + " ," + p.getY() +")");
        }
    }
    public void agregarPunto(Punto p){
        puntos.add(p);
    }
}
