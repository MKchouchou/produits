package org.example;

public  abstract class Quadrilatere {
    //attribut
    //metode concrete
    public void SayHello(){
        System.out.println("je suis une forme geometrique");
    }
    //metode abstraite
    public  abstract  double area();
    public abstract double perimeter();
    public abstract void affiche();
}
