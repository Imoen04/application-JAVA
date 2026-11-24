package tests;

import modele.dao.LocaliteDao;
import modele.Localite;

public class LocaliteDaoTest {
	public static void main(String[] args) {
	Localite uneLocalite = null;
	uneLocalite = LocaliteDao.rechercher("44000");
	System.out.println(uneLocalite.getVille());
	uneLocalite = LocaliteDao.rechercher("44100");
	System.out.println(uneLocalite.getVille());
	}
}
