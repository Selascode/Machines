package fr.insarouen.asi.progav.usine;


public class Rainureuse extends MachineOutil{
    private double x1 =0; 
    private double y1 =0; 
    private double x2 =0; 
    private double y2 =0; 
    public Rainureuse(String nom){
        super(nom); 
    }
    
    public void setReglageMachine(double x1, double y1, double x2, double y2){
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
        return "{rainure de"+String.format("(%d,%d) à (%d,%d)}",x1,y1,x2,y2); 
    }
}
