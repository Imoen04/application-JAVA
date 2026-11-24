package tests;

import modele.Medicament;

public class MedicamentTest {

		public static void main(String[] args) {
		Medicament unMedicament = new Medicament("4RGTF","TRIMYCINE", "Triamcinolone (acétonide) + Néomycine + Nystatine",
				"Ce médicament est un corticoïde à  activité forte ou très forte associé à  un antibiotique et un antifongique, utilisé en application locale dans certaines atteintes cutanées surinfectées.",
				"Ce médicament est contre-indiqué en cas d'allergie à  l'un des constituants, d'infections de la peau ou de parasitisme non traités, d'acné. Ne pas appliquer sur une plaie, ni sous un pansement occlusif.",
				0,"CRT", "Corticoïde, antibiotique et antifongique à  usage local");
		/**Affichage de Visiteur*/
		
		System.out.println(unMedicament.getDepotLegal());
		System.out.println(unMedicament.getNomCommercial());
		System.out.println(unMedicament.getComposition());
		System.out.println(unMedicament.getEffets());
		System.out.println(unMedicament.getContreIndic());
		System.out.println(unMedicament.getPrixEchantillon());
		System.out.println(unMedicament.getCode());
		System.out.println(unMedicament.getLibelle());
		
		System.out.println("--------------------");
		
		unMedicament.setDepotLegal("3NHCG");
		unMedicament.setNomCommercial("PHYSICOR");
		unMedicament.setComposition("Sulbutiamine");
		unMedicament.setEffets("Ce médicament est utilisé pour traiter les baisses d'activité physique ou psychique, souvent dans un contexte de dépression.");
		unMedicament.setContreIndic("");
		unMedicament.setPrixEchantillon(5);
		unMedicament.setCode(null);
		unMedicament.setLibelle("Psychostimulant, antiasthénique");
		
		System.out.println(unMedicament.getDepotLegal());
		System.out.println(unMedicament.getNomCommercial());
		System.out.println(unMedicament.getComposition());
		System.out.println(unMedicament.getEffets());
		System.out.println(unMedicament.getContreIndic());
		System.out.println(unMedicament.getPrixEchantillon());
		System.out.println(unMedicament.getCode());
		System.out.println(unMedicament.getLibelle());
		
		
		}
		
	
	}



