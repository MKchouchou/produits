package org.example;

public class Carre extends Rectangle{
 public Carre(double cote){
      super(cote,cote);
  }
  //redefinition de la methode d'affichage
    public  void  affiche(){
     System.out.println("Carre : "+getlongueur());
    }
}
