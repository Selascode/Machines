package fr.insarouen.asi.progav.usine;

import java.util.Collection;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.ArrayList;
import static java.util.stream.Collectors.*;

public class Chaine<T extends MachineOutil> extends TreeMap<Integer,T> implements Usinage{

    public Chaine(){
        super(); 
    }

    public void addMachine(int position, T machine){
        if (this.containsKey(position)){
            remove(position); 
            this.put(position,machine);
        } else {
            this.put(position, machine);
        }

    }
    

    public void connecterChaine(Chaine<MachineOutil> chaine){
        int pos = this.lastKey()+1; 
        Collection<MachineOutil> machinesAConnecter = new ArrayList<>(this.values()); 
        Chaine<MachineOutil> nvlChaine = new TreeMap<>(this.clone()); 
        for (MachineOutil machine : machinesAConnecter){
            this.put(pos, machine);
            pos++;
        }

    }
    
    public void usiner(Piece p){
        Collection<T> machines = new ArrayList<>(this.values()); 
        p.ajouterUsinage(machines.stream()
                                 .map(e -> e.toString())
                                 .collect(Collectors.joining()));
    }

}
