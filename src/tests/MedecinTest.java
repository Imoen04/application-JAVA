package tests;

import modele.Medecin;
import modele.Localite;
public class MedecinTest {
	public static void main(String[] args) {
		Localite uneLocalite = new Localite("56000", "Vannes");
		Medecin unMedecin = new Medecin("m021", "HOLLAND", "TOM", "3 rue Charles de Gaulle", uneLocalite, "0748928654", "", "Généraliste");
		
		System.out.println(unMedecin.getCodeMed());
		System.out.println(unMedecin.getNom());
		System.out.println(unMedecin.getPrenom());
		System.out.println(unMedecin.getAdresse());
		System.out.println(unMedecin.getLaLocalite());
		System.out.println(unMedecin.getTelephone());
		System.out.println(unMedecin.getPotentiel());
		System.out.println(unMedecin.getSpecialite());
		
		System.out.println("--------------");
		
		unMedecin.setCodeMed("m022");
		unMedecin.setNom("Pattinson");
		unMedecin.setPrenom("Robert");
		unMedecin.setAdresse("4 Avenue Général de gaulle");
		unMedecin.setLaLocalite(uneLocalite);
		unMedecin.setTelephone("0304758294");
		unMedecin.setPotentiel(null);
		unMedecin.setSpecialite("Allergologue");

		System.out.println(unMedecin.getCodeMed());
		System.out.println(unMedecin.getNom());
		System.out.println(unMedecin.getPrenom());
		System.out.println(unMedecin.getAdresse());
		System.out.println(unMedecin.getLaLocalite());
		System.out.println(unMedecin.getTelephone());
		System.out.println(unMedecin.getPotentiel());
		System.out.println(unMedecin.getSpecialite());
		
	}
	
}
