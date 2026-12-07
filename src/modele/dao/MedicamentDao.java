package modele.dao;

import modele.Medicament;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;

public class MedicamentDao {

	private static final String REQUETE_MEDICAMENT =
			"select MED_DEPOTLEGAL, MED_NOMCOMMERCIAL, MED_COMPOSITION, MED_EFFETS, MED_CONTREINDIC, "
			+ "MED_PRIXECHANTILLON, FAM_CODE, FAM_LIBELLE "
			+ "from MEDICAMENT";

	/** Double les apostrophes pour qu'elles ne cassent pas la requete SQL (ex : "l'aspirine"). */
	private static String echapper(String texte) {
		return texte == null ? "" : texte.replace("'", "''");
	}

	/** Retourne le medicament ayant ce depot legal, ou null s'il n'existe pas. */
	public static Medicament rechercher(String depotLegal) {
		Medicament unMedicament = null;
		String requete = REQUETE_MEDICAMENT + " where MED_DEPOTLEGAL = '" + echapper(depotLegal) + "'";
		ResultSet reqSelection = ConnexionMySql.execReqSelection(requete);
		try {
			if (reqSelection.next()) {
				unMedicament = new Medicament(
						reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3),
						reqSelection.getString(4), reqSelection.getString(5), reqSelection.getFloat(6),
						reqSelection.getString(7), reqSelection.getString(8));
			}
		} catch (Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - " + requete);
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unMedicament;
	}

	/** Retourne tous les medicaments, tries par nom commercial. */
	public static ArrayList<Medicament> retournerCollectionDesMedicaments() {
		ArrayList<Medicament> collectionDesMedicaments = new ArrayList<Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(REQUETE_MEDICAMENT + " order by MED_NOMCOMMERCIAL");
		try {
			while (reqSelection.next()) {
				collectionDesMedicaments.add(new Medicament(
						reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3),
						reqSelection.getString(4), reqSelection.getString(5), reqSelection.getFloat(6),
						reqSelection.getString(7), reqSelection.getString(8)));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesMedicaments()");
		}
		ConnexionMySql.fermerConnexionBd();
		return collectionDesMedicaments;
	}

	/** Meme chose sous forme de dictionnaire : cle = depot legal, valeur = medicament. */
	public static HashMap<String, Medicament> retournerDictionnaireDesMedicaments() {
		HashMap<String, Medicament> dictionnaireDesMedicaments = new HashMap<String, Medicament>();
		for (Medicament unMedicament : retournerCollectionDesMedicaments()) {
			dictionnaireDesMedicaments.put(unMedicament.getDepotLegal(), unMedicament);
		}
		return dictionnaireDesMedicaments;
	}

	/** Retourne les medicaments d'une famille (on donne le code famille, ex : "ABP"). */
	public static ArrayList<Medicament> retournerMedicamentsParFamille(String codeFamille) {
		ArrayList<Medicament> collectionDesMedicaments = new ArrayList<Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				REQUETE_MEDICAMENT + " where FAM_CODE = '" + echapper(codeFamille) + "' order by MED_NOMCOMMERCIAL");
		try {
			while (reqSelection.next()) {
				collectionDesMedicaments.add(new Medicament(
						reqSelection.getString(1), reqSelection.getString(2), reqSelection.getString(3),
						reqSelection.getString(4), reqSelection.getString(5), reqSelection.getFloat(6),
						reqSelection.getString(7), reqSelection.getString(8)));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("erreur retournerMedicamentsParFamille()");
		}
		ConnexionMySql.fermerConnexionBd();
		return collectionDesMedicaments;
	}

	/**
	 * Retourne la liste des familles (sans doublon), triee par code.
	 * Chaque element est un tableau de 2 cases : [0] = code famille, [1] = libelle.
	 */
	public static ArrayList<String[]> retournerFamilles() {
		ArrayList<String[]> lesFamilles = new ArrayList<String[]>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				"select distinct FAM_CODE, FAM_LIBELLE from MEDICAMENT order by FAM_CODE");
		try {
			while (reqSelection.next()) {
				lesFamilles.add(new String[] { reqSelection.getString(1), reqSelection.getString(2) });
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("erreur retournerFamilles()");
		}
		ConnexionMySql.fermerConnexionBd();
		return lesFamilles;
	}

	/** Libelle d'une famille, ou null si le code famille n'existe pas. */
	public static String libelleFamille(String codeFamille) {
		String libelleFamille = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				"select FAM_LIBELLE from MEDICAMENT where FAM_CODE = '" + echapper(codeFamille) + "' limit 1");
		try {
			if (reqSelection.next()) {
				libelleFamille = reqSelection.getString(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return libelleFamille;
	}

	/**
	 * Ajoute un medicament ; retourne 1 si l'insertion a reussi, 0 sinon.
	 * Le libelle de la famille est repris de celui des medicaments deja presents.
	 */
	public static int ajouter(String depotLegal, String nomCommercial, String codeFamille,
			String composition, String effets, String contreIndic) {
		String libelleFamille = libelleFamille(codeFamille);
		int nbLignesInserees = ConnexionMySql.execReqMaj(
				"insert into MEDICAMENT (MED_DEPOTLEGAL, MED_NOMCOMMERCIAL, MED_COMPOSITION, MED_EFFETS, "
				+ "MED_CONTREINDIC, FAM_CODE, FAM_LIBELLE) values ('" + echapper(depotLegal) + "','"
				+ echapper(nomCommercial) + "','" + echapper(composition) + "','" + echapper(effets) + "','"
				+ echapper(contreIndic) + "','" + echapper(codeFamille) + "','" + echapper(libelleFamille) + "')");
		ConnexionMySql.fermerConnexionBd();
		return nbLignesInserees;
	}
}
