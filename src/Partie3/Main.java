package Partie3;

import Partie1.CompteBancaire;
import Partie2.Banque;
public class Main {
public static void main(String[] args) {
	
	Banque b = new Banque("MarocBank", 1500);
	CompteBancaire c1 = new CompteBancaire("Hanan", 1000, 500);
	CompteBancaire c2 = new CompteBancaire("Nada" , 2000, 300);
	CompteBancaire c3 = new CompteBancaire("Said" , 500, 200);
	
	b.ajouterCompte(c1);
	b.ajouterCompte(c2);
	b.ajouterCompte(c3);
	
	c1.deposer(200);
	c1.retirer(300);
	
	c2.virementVers(c3,  400);
	
	  b.afficherTous();
	  
	c2.calculerSoldeAvecInterets();
c2.calculerSoldeAvecInterets(0.015);
	System.out.println("Nombre de comptes: " + CompteBancaire.getNbComptes());
	System.out.println("Taux interet: " + CompteBancaire.getTauxInteretAnnuel());
  }
}
