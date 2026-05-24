package fr.insarouen.asi.progav.usine;

public class MachineNonRegleeException extends Exception{
    
    public MachineNonRegleeException(){
        super(); 
    }
    
    public MachineNonRegleeException(String message){
        super(message); 
    }
}
