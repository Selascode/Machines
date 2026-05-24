package fr.insarouen.asi.progav.usine;

public abstract class MachineOutil implements Usinage {
        private String nom; 
        private boolean etat = false; 
        private Chaine<MachineOutil> chaine = null; 
        protected MachineOutil(String nom){
            this.nom = nom; 
        }

        protected void reglerMachine(){
            this.etat = true; 
        }

        protected abstract void usinerPiece(Piece piece) throws MachineNonRegleeException; 

        public boolean IsMachineReglee(){
            return this.etat;  
        }
        
        public String getNom(){
            return this.nom; 
        }
        public Chaine<MachineOutil> getChaine(){
            return this.chaine;  
        }
        public void setChaine(Chaine<MachineOutil> val){
            val.addMachine(val.size(),this);
            this.chaine = val; 
        }

        public abstract String toString();

        @Override
        public void usiner(Piece piece) throws MachineNonRegleeException{
            piece.ajouterUsinage(this.toString());
        }

}
