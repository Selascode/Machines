package fr.insarouen.asi.progav.usine;

public class Piece {
    private  static int compteur  = 0; 
    private final int numeroSerie; 
    private String usinage = ""; 

    public Piece(){
        compteur++; 
        numeroSerie = compteur; 
    }

    public void ajouterUsinage(String descriptionUsinage){
        this.usinage += descriptionUsinage; 
    }

    public int getNumSerie(){
        return numeroSerie; 
    }

    public String toString(){
        return "Piece "+numeroSerie+" : "+ this.usinage; 
    }
}
