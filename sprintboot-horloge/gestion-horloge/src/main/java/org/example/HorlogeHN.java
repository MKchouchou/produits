package org.example;

public class HorlogeHN {
    //attribut de classe
    public static  int nbHorloge = 0;
    //attributs d'instance
    private  int heure;
    protected int minute;

    //constructeur
    public HorlogeHN(int heure, int minute){
        this.heure = heure;
        this.minute = minute;
        nbHorloge++;
    }
    //getter et  setter
    public int getHeure(){
        return  heure;
    }
    public  void setHeure(int heure){
        this.heure = heure;
    }
    public int getMinute(){
        return minute;
    }
    public void setMinute(int minute){
        this.minute =minute;
    }
    //methode d'affichage
    public  void affiche(){
        System.out.print(heure+ "h " +minute+ "Min ");
    }

    //autre methode
    public void incrementHeure(){
       heure = (heure + 1) % 24;
       if (minute == 59);
       minute = 0;
    }
    public void incrementMinute(){
        if (minute == 59){
            incrementHeure();
            minute = 0;
        }
        else
            minute++;
    }
}
