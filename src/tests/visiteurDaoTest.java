
package tests;

import modele.Visiteur;
import modele.dao.VisiteurDao;

import java.util.HashMap;

/**
 * TODO Pour changer le modeele de ce commentaire de type genere, allez :
 * Fenetre - Preferences - Java - Style de code - Modeles de code
 */
public class visiteurDaoTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		HashMap<String,Visiteur> unDicco = new HashMap<String,Visiteur>();
		unDicco =	VisiteurDao.retournerDiccoDesVisiteurs();
		if (unDicco.containsKey("m002")){
			System.out.println(unDicco.get("m002").getNom());
		}

	}
}
