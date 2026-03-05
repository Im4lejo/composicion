package com.figuras;
import java.lang.*;
public class Pendiente {
    Punto a;
    Punto b;
    public Pendiente (double x1,double y1, double x2 , double y2){

        a = new Punto(x1,y1);
        b = new Punto(x2,y2);
    }


    public double calcPendiente (){
        return ((b.getY() - a.getY() ) / (b.getX() - a.getX()));
    }
    public double calcLongPendiente (){
        double totX = b.getX() - a.getX();
        double totY = b.getY() - a.getY();
        return Math.sqrt((Math.pow(totX,totX)) + (Math.pow(totY, totY))); //d=(x2​−x1​)2+(y2​−y1​)2
    }
    public void impr (){
        System.out.println(a.getY());
        System.out.println("El valor de la pendiente es : " + calcPendiente());
        System.out.println("El valor de la longitud desde el punto a, hasta el punto b de la pendiente es: " + calcLongPendiente());
    }
    public void imprimirPendiente (double pendiente){
           
        if (calcPendiente() < 0) {
            System.out.println("La recta desciende de izquierda a derecha.");
        }else if (calcPendiente() == 0) {
            System.out.println("La recta es horizontal.");
        }else if (calcPendiente() > 0){
            System.out.println("La recta asciende de izquierda a derecha.");
        }else{
            System.out.println(" La recta es vertical.");
        }
    }
}
