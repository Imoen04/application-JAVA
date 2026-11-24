
package modele.dao;

import modele.Visiteur;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import modele.Localite;


/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class VisiteurDao {
	
	public static Visiteur rechercher(String matricule){
		Visiteur unVisiteur= null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITEUR where MATRICULE ='"+matricule+"'");
		try {
			if (reqSelection.next()) {
				Localite uneLocalite = new Localite();
				uneLocalite =LocaliteDao.rechercher(reqSelection.getString(7));
				unVisiteur = new Visiteur(
                        reqSelection.getString(1),
                        reqSelection.getString(2),
                        reqSelection.getString(3),
                        reqSelection.getString(4),
                        reqSelection.getString(5),
                        uneLocalite,
                        reqSelection.getString(6),
                        reqSelection.getDate(1),
                        reqSelection.getInt(1),
                        reqSelection.getString(7),
                        reqSelection.getString(8));
            }
		}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select * from VISITEUR where MATRICULE ='"+matricule+"'");
			e.printStackTrace();
			}
		ConnexionMySql.fermerConnexionBd();
		return unVisiteur;
	}
	
	public static ArrayList<Visiteur> retournerCollectionDesMedecins(){
		ArrayList<Visiteur> collectionDesVisiteurs = new ArrayList<Visiteur>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MATRICULE from MEDICAMENT");
		try{
		while (reqSelection.next()) {
			String codevisiteur = reqSelection.getString(1);
		    collectionDesVisiteurs.add(VisiteurDao.rechercher(codevisiteur));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesMedecins()");
		}
		return collectionDesVisiteurs;
	}
	
	public static HashMap<String,Visiteur> retournerDictionnaireDesMedecins(){
		HashMap<String, Visiteur> diccoDesVisiteurs = new HashMap<String, Visiteur>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MATRICULE from MEDICAMENT");
		try{
		while (reqSelection.next()) {
			String matricule = reqSelection.getString(1);
		    diccoDesVisiteurs.put(matricule, VisiteurDao.rechercher(matricule));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDiccoDesVisiteurs()");
		}
		return diccoDesVisiteurs;
	}

	public static HashMap<String, Visiteur> retournerDiccoDesVisiteurs() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

}
