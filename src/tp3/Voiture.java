package tp3;

public class Voiture extends Vehicule{
    private int nbPortes;
    public Voiture (String matricule, String marque, int nbPortes){
        super(matricule, marque);
        this.nbPortes = nbPortes;
    }
    public void stationner (){
        System.out.println("Le voiture se gare dans la place standard.");
    
    }
    public void afficher(int nbPortes){
        super.afficher ();
        System.out.println("Nombre de portes" + nbPortes);
    }
}
