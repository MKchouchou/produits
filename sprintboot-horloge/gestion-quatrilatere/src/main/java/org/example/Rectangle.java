package org.example;

public  class Rectangle extends Quadrilatere{
    private double longueur;
    private double largeur;
    public Rectangle(double longueur, double largeur){
        this.longueur = longueur;
        this.largeur = largeur;
    }
    // getter
    public

    //redefinition des methodes
    public double area() {
        return longueur * largeur;
    }

    public double perimeter() {
        return (longueur +largeur) * 2;
    }
    public void affiche(){
        System.out.println("Rectangle : "+ longueur + "X"+largeur);
    }
}
