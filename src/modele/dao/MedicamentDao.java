
package modele.dao;

import modele.Medicament;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;



/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class MedicamentDao {
	
	public static Medicament rechercher(String depotLegal){
		Medicament unMedicament= null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDECIN where CODEMED ='"+depotLegal+"'");
		try {
			if (reqSelection.next()) {
                unMedicament = new Medicament(
                        reqSelection.getString(1),
                        reqSelection.getString(2),
                        reqSelection.getString(3),
                        reqSelection.getString(4),
                        reqSelection.getString(5),
                        reqSelection.getFloat(6),
                        reqSelection.getString(7),
                        reqSelection.getString(8));
            }
		}
		catch(Exception e) {
			System.out.println("erreur reqSelection.next() pour la requete - select MED_DEPOTLEGAL from MEDICAMENT WHERE ='"+depotLegal+"'");
			e.printStackTrace();
			}
		ConnexionMySql.fermerConnexionBd();
		return unMedicament;
	}
	
	public static ArrayList<Medicament> retournerCollectionDesMedecins(){
		ArrayList<Medicament> collectionDesMedicaments = new ArrayList<Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT");
		try{
		while (reqSelection.next()) {
			String codeMedicament = reqSelection.getString(1);
		    collectionDesMedicaments.add(MedicamentDao.rechercher(codeMedicament));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerCollectionDesMedecins()");
		}
		return collectionDesMedicaments;
	}
	
	public static HashMap<String,Medicament> retournerDictionnaireDesMedecins(){
		HashMap<String, Medicament> diccoDesMedicament = new HashMap<String, Medicament>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT");
		try{
		while (reqSelection.next()) {
			String depotLegal = reqSelection.getString(1);
		    diccoDesMedicament.put(depotLegal, MedicamentDao.rechercher(depotLegal));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			System.out.println("erreur retournerDiccoDesMedicaments()");
		}
		return diccoDesMedicament;
	}

	public static HashMap<String, Medicament> retournerDictionnaireDesMedicaments() {
		// TODO Stub de la méthode généré automatiquement
		return null;
	}

}
