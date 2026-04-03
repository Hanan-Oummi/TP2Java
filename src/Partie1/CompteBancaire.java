package Partie1;
public class CompteBancaire {
	private int numero;
	private String titulaire;
	private double solde;
	private double decouvertAutorise;
	
	private static int nbComptes = 0;
	private static double tauxInteretAnnuel = 0.03;
	
	public CompteBancaire() {
		nbComptes++;
		this.numero = nbComptes;
		this.titulaire = "Inconnu";
		this.solde = 0;
		this.decouvertAutorise = 0;
	}
	
	public CompteBancaire(String titulaire, double solde, double decouvert) {
		nbComptes++;
		this.numero = nbComptes;
		this.titulaire = titulaire;
		this.solde = solde;
		this.decouvertAutorise = decouvert;
	}
	
	public String getTitulaire() {
		return titulaire;
	}
	
	public void setTitulaire(String titulaire) {
		if(titulaire != null && !titulaire.equals(" ")) {
			this.titulaire = titulaire;
		}
	}
	
	public double getSolde() {
		return solde;
	}
	
	public void setDecouvertAutorise(double d) {
		if(d >= 0) {
			this.decouvertAutorise = d;
		}
	}
	
	public void afficher() {
		System.out.println("Numero: " +numero);
		System.out.println("Titulaire: " +titulaire);
		System.out.println("Solde: " +solde);
		System.out.println("Decouvert: "+ decouvertAutorise);
	}
	
	public void deposer(double montant) {
		if (montant > 0) {
			solde += montant;
		} else {
			System.out.println("montant de dépot invalide");
		}
	}
	
	public void retirer(double montant) {
		if (montant > 0 && solde - montant >= -decouvertAutorise) {
			solde -= montant;
		} else {
			System.out.println("retrait refusé");
		}
	}
	
	public void virementVers(CompteBancaire autre, double montant) {
		if (montant > 0 && solde - montant >= -decouvertAutorise) {
			this.retirer(montant);
			autre.deposer(montant);
		} else {
			System.out.println("virement impossible : montant ou solde insuffisant");
		}
	}
	public double calculerSoldeAvecInterets() {
		solde = solde + solde * tauxInteretAnnuel;
		return solde;
	}
	
	public double calculerSoldeAvecInterets(double bonus) {
		solde = solde + solde * (tauxInteretAnnuel + bonus);
		return solde;
	}
	
	public static int getNbComptes() {
		return nbComptes;
	}
	
	public static double getTauxInteretAnnuel() {
		return tauxInteretAnnuel;
	}
	public static void setTauxInteretAnnuel(double t) {
		tauxInteretAnnuel = t;
	}

}
