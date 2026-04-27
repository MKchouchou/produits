package org.example;

public class HorlogeHMS extends  HorlogeHN{
    private  int seconde;
    public HorlogeHMS(int heure, int minute, int seconde){
        super(heure,minute);
        this.seconde = seconde;
    }

    public int getSeconde() {
        return seconde;
    }

    public void setSeconde(int seconde) {
        this.seconde = seconde;
    }
    public  void incrementerseconde(){
        seconde = (seconde +1) % 60;
    }
    // redefinition de la methode affiche
public void affiche(){
        super.affiche();
        System.out.println(seconde+"s");
}

    public void incrementerMinute() {

    }
}
