/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package fr.insarouen.asi.progav.examen;

import fr.insarouen.asi.progav.usine.Chaine;
import fr.insarouen.asi.progav.usine.MachineNonRegleeException;
import fr.insarouen.asi.progav.usine.MachineOutil;
import fr.insarouen.asi.progav.usine.Perceuse;
import fr.insarouen.asi.progav.usine.Piece;
import fr.insarouen.asi.progav.usine.Rainureuse;

/**
 *
 * @author nicolas
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws MachineNonRegleeException {
        Perceuse p1 = new Perceuse("p1");
        Perceuse p2 = new Perceuse("p2");
        Perceuse p3 = new Perceuse("p3");        
        Rainureuse r1 = new Rainureuse("r1");
        Rainureuse r2 = new Rainureuse("r2");
        
        p1.setReglageMachine(1, 1, 3);
        p2.setReglageMachine(2, 2, 5);
        p3.setReglageMachine(3, 3, 7);
        
        r1.setReglageMachine(1, 1, 10, 10);
        r2.setReglageMachine(2, 20, 20, 2);
        
        Chaine<MachineOutil> c1 = new Chaine<MachineOutil>();
        c1.addMachine(10, r2);
        c1.addMachine(1, p1);
        c1.addMachine(3, r1);
        c1.addMachine(2, p2);
        
        
        Rainureuse r3 = new Rainureuse("r3");
        r3.setReglageMachine(30, 3, 3, 30);
        
        Chaine<Rainureuse> c2 = new Chaine<Rainureuse>();
        c2.addMachine(1, r3);
        
        c1.connecterChaine(c2);
        
        Piece piece1 = new Piece();
        c1.usiner(piece1);
        Piece piece2 = new Piece();
        c1.usiner(piece2);
        System.out.println(piece1);
        System.out.println(piece2);        
    }

}

