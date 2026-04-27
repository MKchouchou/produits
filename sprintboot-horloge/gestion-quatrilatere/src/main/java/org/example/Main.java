package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Quadrilatere quadrilatere = new Rectangle(12,25);
        Rectangle rectangle = new Rectangle(14,23);
        quadrilatere.affiche();
        rectangle.affiche();
        System.out.println("perimetre : "+rectangle.perimeter());
        // creation des carre
        Carre carre = new Carre(12);
        carre.affiche();
        System.out.println("Aire Carre : "+carre.perimeter());

        //creation arraylist
        ArrayList<Quadrilatere> quadrilateres = new ArrayList<>();
        quadrilateres.add(rectangle);
        quadrilateres.add(carre);
        System.out.println("Taille du quadrilatere");

    }
}