
package tests;

import modele.Medicament;
import modele.dao.MedicamentDao;

import java.util.HashMap;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class MedicamentDaoTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		HashMap<String,Medicament> unDicco = new HashMap<String,Medicament>();
		unDicco =	MedicamentDao.retournerDictionnaireDesMedicaments();
		if (unDicco.containsKey("m002")){
			System.out.println(unDicco.get("m002").getNomCommercial());
		}

	}
}
