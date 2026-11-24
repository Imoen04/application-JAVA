package tests;

import modele.Localite;

public class LocaliteTest {
	public static void main(String[] args) {
		Localite uneLocalite = new Localite("56000", "Vannes");
		
		System.out.println(uneLocalite.getCodePostal());
		System.out.println(uneLocalite.getVille());
		
		uneLocalite.setCodePostal("44000");
		uneLocalite.setVille("Nantes");
		
		System.out.println(uneLocalite.getCodePostal());
		System.out.println(uneLocalite.getVille());
	}
	
}
