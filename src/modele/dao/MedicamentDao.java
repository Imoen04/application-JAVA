package modele.dao;

import modele.Medicament;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * DAO des medicaments (meme style que MedecinDao, via ConnexionMySql).
 * Table unique MEDICAMENT (d'apres medicament.csv) :
 * MED_DEPOTLEGAL, MED_NOMCOMMERCIAL, MED_COMPOSITION, MED_EFFETS, MED_CONTREINDIC,
 * MED_PRIXECHANTILLON, FAM_CODE, FAM_LIBELLE (la famille est stockee dans la meme table).
 */
public class MedicamentDao {

	// Requete de base : l'ordre des colonnes correspond au constructeur de Medicament
	private static final String SELECT_MEDICAMENT =
			"select MED_DEPOTLEGAL, MED_NOMCOMMERCIAL, MED_COMPOSITION, MED_EFFETS, MED_CONTREINDIC, "
			+ "MED_PRIXECHANTILLON, FAM_CODE, FAM_LIBELLE "
			+ "from MEDICAMENT where 1 = 1";

	private static String echapper(String s) {
		return s == null ? "" : s.replace("'", "''");
	}

	private static Medicament construire(ResultSet rs) throws SQLException {
		return new Medicament(
				rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
				rs.getString(5), rs.getFloat(6), rs.getString(7), rs.getString(8));
	}

	public static Medicament rechercher(String depotLegal) {
		Medicament unMedicament = null;
		String requete = SELECT_MEDICAMENT + " and MED_DEPOTLEGAL = '" + echapper(depotLegal) + "'";
		ResultSet reqSelection = ConnexionMySql.execReqSelection(requete);
		try {
			if (reqSelection.next()) {
				unMedicament = construire(reqSelection);
			}
		} catch (Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - " + requete);
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unMedicament;
	}

	public static ArrayList<Medicament> retournerCollectionDesMedicaments() {
		ArrayList<Medicament> collection = new ArrayList<Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(SELECT_MEDICAMENT + " order by MED_NOMCOMMERCIAL");
		try {
			while (reqSelection.next()) {
				collection.add(construire(reqSelection));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesMedicaments()");
		}
		ConnexionMySql.fermerConnexionBd();
		return collection;
	}

	public static HashMap<String, Medicament> retournerDictionnaireDesMedicaments() {
		HashMap<String, Medicament> dicco = new HashMap<String, Medicament>();
		for (Medicament m : retournerCollectionDesMedicaments()) {
			dicco.put(m.getDepotLegal(), m);
		}
		return dicco;
	}

	/** Medicaments d'une famille (code famille). */
	public static ArrayList<Medicament> retournerMedicamentsParFamille(String codeFamille) {
		ArrayList<Medicament> collection = new ArrayList<Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				SELECT_MEDICAMENT + " and FAM_CODE = '" + echapper(codeFamille) + "' order by MED_NOMCOMMERCIAL");
		try {
			while (reqSelection.next()) {
				collection.add(construire(reqSelection));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("erreur retournerMedicamentsParFamille()");
		}
		ConnexionMySql.fermerConnexionBd();
		return collection;
	}

	/** Libelle d'une famille, ou null si le code n'existe pas. */
	public static String libelleFamille(String codeFamille) {
		String libelle = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				"select FAM_LIBELLE from MEDICAMENT where FAM_CODE = '" + echapper(codeFamille) + "' limit 1");
		try {
			if (reqSelection.next()) {
				libelle = reqSelection.getString(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return libelle;
	}

	/**
	 * Ajoute un medicament ; retourne 1 si l'insertion a reussi, 0 sinon.
	 * Le libelle de la famille est repris de celui des medicaments deja presents.
	 */
	public static int ajouter(String depotLegal, String nomCommercial, String codeFamille,
			String composition, String effets, String contreIndic) {
		String libelle = libelleFamille(codeFamille);
		int nb = ConnexionMySql.execReqMaj(
				"insert into MEDICAMENT (MED_DEPOTLEGAL, MED_NOMCOMMERCIAL, MED_COMPOSITION, MED_EFFETS, "
				+ "MED_CONTREINDIC, FAM_CODE, FAM_LIBELLE) values ('" + echapper(depotLegal) + "','"
				+ echapper(nomCommercial) + "','" + echapper(composition) + "','" + echapper(effets) + "','"
				+ echapper(contreIndic) + "','" + echapper(codeFamille) + "','" + echapper(libelle) + "')");
		ConnexionMySql.fermerConnexionBd();
		return nb;
	}
}
