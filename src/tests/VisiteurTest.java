package tests;

import modele.Visiteur;

import java.sql.Date;

import modele.Localite;

public class VisiteurTest {
	public static void main(String[] args) {
	Localite uneLocalite = new Localite("44000","Nantes");
	Visiteur unVisiteur = new Visiteur("hellec","oceane", "ohellec", "password",
			null, uneLocalite,"07624855874",Date.valueOf("2026-11-20 00:00:00"), 800, "SW", "SWISS");
	/**Affichage de Visiteur*/
	
	System.out.println(unVisiteur.getNom());
	System.out.println(unVisiteur.getPrenom());
	System.out.println(unVisiteur.getLogin());
	System.out.println(unVisiteur.getMdp());
	System.out.println(unVisiteur.getAdresse());
	System.out.println(unVisiteur.getUneLocalite());
	System.out.println(unVisiteur.getTelephone());
	System.out.println(unVisiteur.getDateEntree());
	System.out.println(unVisiteur.getPrime());
	System.out.println(unVisiteur.getCodeUnite());
	System.out.println(unVisiteur.getNomUnite());
	
	/**Modification de Visiteur*/
	
	unVisiteur.setNom("blanchemin");
	unVisiteur.setPrenom("manon");
	unVisiteur.setLogin("mblanchemin");
	unVisiteur.setMdp("gnjrjecn");
	unVisiteur.setAdresse("(bouevard Victor Hugo");
	unVisiteur.setTelephone("09572894747");
	unVisiteur.setDateEntree(Date.valueOf("2026-11-10 00:00:00"));
	unVisiteur.setCodeUnite("BO");
	unVisiteur.setNomUnite("BOURDIN");
	
	/**Affichage de Visiteur après modification*/
	
	System.out.println(unVisiteur.getNom());
	System.out.println(unVisiteur.getPrenom());
	System.out.println(unVisiteur.getLogin());
	System.out.println(unVisiteur.getMdp());
	System.out.println(unVisiteur.getAdresse());
	System.out.println(unVisiteur.getUneLocalite());
	System.out.println(unVisiteur.getTelephone());
	System.out.println(unVisiteur.getDateEntree());
	System.out.println(unVisiteur.getPrime());
	System.out.println(unVisiteur.getCodeUnite());
	System.out.println(unVisiteur.getNomUnite());
	}
}
