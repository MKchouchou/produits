package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        HorlogeHN hm = new HorlogeHN( 23, 59);
        hm.incrementHeure();
        System.out.println("Nombre d'horloge cree : "+HorlogeHN.nbHorloge);
        hm.affiche();
        System.out.println();


        //creation des objets d'horlogesHMS
        HorlogeHMS hms = new HorlogeHMS(23,59,59);
        hms.incrementerMinute();
        System.out.println("Nombre d'horloge cree : "+HorlogeHMS.nbHorloge);
        hm.affiche();
        // notion de polymorphisme
        hm = new HorlogeHN(23, 45);
        hms = new HorlogeHMS(20, 30, 29);
        hm.affiche();
        hms.affiche();

        HorlogeHN tab[] = new HorlogeHN[4];
        tab[0] = hm;
        tab[1] = hms;
        tab[2]= new HorlogeHN(21, 23);
        tab[3]= new HorlogeHMS(13,45,55);

        //foreach (permet de paracourir entierement un element iterable)
        for(HorlogeHN horlogeHN : tab){
            horlogeHN.affiche();
            horlogeHN.incrementHeure();
            horlogeHN.affiche();
        }
    }
}