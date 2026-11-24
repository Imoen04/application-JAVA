package service;

import modele.Localite;
import modele.dao.LocaliteDao;

class LocaliteService {
	public static Localite rechercherLocalite(String unCodePostal){
		Localite uneLocalite = null;
		try{
		if (unCodePostal==null) {
            throw new Exception("Donnee obligatoire : code");
        }
		uneLocalite = LocaliteDao.rechercher(unCodePostal);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return uneLocalite;
	}
}
