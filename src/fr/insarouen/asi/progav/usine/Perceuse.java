package fr.insarouen.asi.progav.usine;

public class Perceuse extends MachineOutil{
    private double x =0; 
    private double y =0; 
    private double diametre=0; 
    public Perceuse(String nom){
        super(nom); 
    }
    
    public void setReglageMachine(double x, double y, double diametre){
        this.x = x;
        this.y = y;
        this.diametre = diametre;
        this.reglerMachine();
    }

    protected void usinerPiece(Piece piece) throws MachineNonRegleeException{
        if (this.IsMachineReglee()){
            this.usiner(piece);
        } else {
            throw new MachineNonRegleeException(); 
        }  
    }; 

    @Override
    public String toString(){
        return "{trou de "+diametre+"mm en "+String.format("(%d,%d)}",x,y); 
    }
}
