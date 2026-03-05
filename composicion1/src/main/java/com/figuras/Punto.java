package com.figuras;

public class Punto {
        double x, y; /* Atributos que identifican el valor de las coordenadas (x,y) del círculo */
    /**
    * Constructor de la clase Punto
    * @param x Parámetro que define la coordenada x de un punto
    * @param y Parámetro que define la coordenada y de un punto
    */
    Punto(double x, double y) {

    this.x = x;
    this.y = y;
    }
    /**
    * Método que devuelve el valor de la coordenada x de un punto
    * @return El valor de la coordenada x de un punto
    */
    double getX() {
    return x;
    }
    /**
    * Método que establece el valor de la coordenada x de un punto
    * @param Parámetro que define el valor de la coordenada x de un punto
    */
    void setX(double x) {
    this.x = x;
    }
    /**
    * Método que devuelve el valor de la coordenada y de un punto
    * @return El valor de la coordenada y de un punto
    */
    double getY() {
    return y;
    }
   
    /**
    * Método que establece el valor de la coordenada y de un punto
    * @param Parámetro que define el valor de la coordenada y de un * punto
    */
    void setY(double y) {
    this.y = y;
    }
}
