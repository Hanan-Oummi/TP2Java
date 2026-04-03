package Partie2;

import Partie1.CompteBancaire;

public class Banque {
private String nom;
private CompteBancaire[] comptes;
private int nbActuels;

public Banque(String nom, int capacite) {
	this.nom = nom;
	comptes = new CompteBancaire[capacite];
	nbActuels = 0;
}

public void ajouterCompte(CompteBancaire c) {
	if(nbActuels < comptes.length) {
		comptes[nbActuels] = c;
		nbActuels++;
	}else {
		System.out.println("Banque plein");
	}
}

public void afficherTous() {
	System.out.println("nom de la banque:" + nom);
	for (int i = 0; i < nbActuels; i++) {
		comptes[i].afficher();
	}
 }
}
