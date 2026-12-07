package modele.dao;

import modele.Visiteur;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * DAO des visiteurs et de leur stock d'echantillons.
 *
 */
public class VisiteurDao {

	// Requete de base : l'ordre des colonnes correspond au constructeur de Visiteur.
	private static final String REQUETE_VISITEUR =
			"select MATRICULE, NOM, PRENOM, LOGIN, MDP, ADRESSE, TELEPHONE, DATEENTREE, PRIME, "
			+ "CODEUNIT, NOMUNIT from VISITEUR where 1 = 1";

	private static final String TABLE_STOCK = "STOCK";

	
	private static String echapper(String texte) {
		return texte == null ? "" : texte.replace("'", "''");
	}


	private static Visiteur construire(ResultSet resultat) throws SQLException {
		return new Visiteur(
				resultat.getString(1), resultat.getString(2), resultat.getString(3),
				resultat.getString(4), resultat.getString(5), resultat.getString(6),
				resultat.getString(7), resultat.getDate(8), resultat.getInt(9),
				resultat.getString(10), resultat.getString(11));
	}

	
	public static Visiteur rechercher(String matricule) {
		Visiteur unVisiteur = null;
		String requete = REQUETE_VISITEUR + " and MATRICULE = '" + echapper(matricule) + "'";
		ResultSet reqSelection = ConnexionMySql.execReqSelection(requete);
		try {
			if (reqSelection.next()) {
				unVisiteur = construire(reqSelection);
			}
		} catch (Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - " + requete);
			e.printStackTrace();
		}
		ConnexionMySql.fermerConnexionBd();
		return unVisiteur;
	}

	/** Retourne tous les visiteurs, tries par nom. */
	public static ArrayList<Visiteur> retournerCollectionDesVisiteurs() {
		ArrayList<Visiteur> collectionDesVisiteurs = new ArrayList<Visiteur>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(REQUETE_VISITEUR + " order by NOM, PRENOM");
		try {
			while (reqSelection.next()) {
				collectionDesVisiteurs.add(construire(reqSelection));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesVisiteurs()");
		}
		ConnexionMySql.fermerConnexionBd();
		return collectionDesVisiteurs;
	}

	/** Ajoute un visiteur ; retourne 1 si l'insertion a reussi, 0 sinon. */
	public static int ajouter(Visiteur unVisiteur) {
		// la date est optionnelle : sans date on insere NULL
		String dateEntree = unVisiteur.getDateEntree() == null ? "null" : "'" + unVisiteur.getDateEntree() + "'";
		int nbLignesInserees = ConnexionMySql.execReqMaj(
				"insert into VISITEUR (MATRICULE, NOM, PRENOM, LOGIN, MDP, ADRESSE, TELEPHONE, DATEENTREE, "
				+ "PRIME, CODEUNIT, NOMUNIT) values ('"
				+ echapper(unVisiteur.getMatricule()) + "','" + echapper(unVisiteur.getNom()) + "','"
				+ echapper(unVisiteur.getPrenom()) + "','" + echapper(unVisiteur.getLogin()) + "','"
				+ echapper(unVisiteur.getMdp()) + "','" + echapper(unVisiteur.getAdresse()) + "','"
				+ echapper(unVisiteur.getTelephone()) + "'," + dateEntree + ","
				+ unVisiteur.getPrime() + ",'" + echapper(unVisiteur.getCodeUnite()) + "','"
				+ echapper(unVisiteur.getNomUnite()) + "')");
		ConnexionMySql.fermerConnexionBd();
		return nbLignesInserees;
	}

	/**
	 * Stock d'echantillons d'un visiteur.
	 * Chaque element est un tableau de 3 cases : [0] = depot legal, [1] = nom commercial, [2] = quantite en stock.
	 */
	public static ArrayList<String[]> retournerStockVisiteur(String matricule) {
		ArrayList<String[]> lesLignesDeStock = new ArrayList<String[]>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				"select s.MED_DEPOTLEGAL, m.MED_NOMCOMMERCIAL, s.STOCK "
				+ "from " + TABLE_STOCK + " s, MEDICAMENT m "
				+ "where s.MED_DEPOTLEGAL = m.MED_DEPOTLEGAL and s.MATRICULE = '" + echapper(matricule) + "' "
				+ "order by m.MED_NOMCOMMERCIAL");
		try {
			while (reqSelection.next()) {
				lesLignesDeStock.add(new String[] { reqSelection.getString(1), reqSelection.getString(2),
						reqSelection.getString(3) });
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("erreur retournerStockVisiteur()");
		}
		ConnexionMySql.fermerConnexionBd();
		return lesLignesDeStock;
	}

	/**
	 * Ajoute une quantite d'echantillons au stock d'un visiteur.
	 * Si le visiteur a deja cet echantillon, la quantite est ajoutee a l'ancienne ;
	 * sinon on cree une nouvelle ligne dans la table du stock. Retourne 1 si ca a reussi, 0 sinon.
	 */
	public static int ajouterQuantite(String matricule, String depotLegal, int quantite) {
		String condition = "MATRICULE = '" + echapper(matricule) + "' and MED_DEPOTLEGAL = '"
				+ echapper(depotLegal) + "'";

		// 1) le visiteur a-t-il deja cet echantillon ?
		boolean dejaEnStock = false;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select STOCK from " + TABLE_STOCK + " where " + condition);
		try {
			dejaEnStock = reqSelection.next();
		} catch (Exception e) {
			e.printStackTrace();
			ConnexionMySql.fermerConnexionBd();
			return 0;
		}
		ConnexionMySql.fermerConnexionBd();

		// 2) oui : on augmente la quantite ; non : on cree la ligne
		int nbLignesModifiees;
		if (dejaEnStock) {
			nbLignesModifiees = ConnexionMySql.execReqMaj(
					"update " + TABLE_STOCK + " set STOCK = STOCK + " + quantite + " where " + condition);
		} else {
			nbLignesModifiees = ConnexionMySql.execReqMaj(
					"insert into " + TABLE_STOCK + " (MATRICULE, MED_DEPOTLEGAL, STOCK) values ('"
					+ echapper(matricule) + "','" + echapper(depotLegal) + "'," + quantite + ")");
		}
		ConnexionMySql.fermerConnexionBd();
		return nbLignesModifiees;
	}
}
