package modele;

import java.sql.Date;

/**
 * Un visiteur medical. Ajout du matricule (absent de la version precedente)
 * et suppression du constructeur vide "stub" qui ne remplissait rien.
 */
public class Visiteur {
	protected String matricule;
	protected String nom;
	protected String prenom;
	protected String login;
	protected String mdp;
	protected String adresse;
	protected String telephone;
	protected Date dateEntree;
	protected int prime;
	protected String codeUnite;
	protected String nomUnite;

	public Visiteur(String matricule, String nom, String prenom, String login, String mdp,
			String adresse, String telephone, Date dateEntree, int prime,
			String codeUnite, String nomUnite) {
		this.matricule = matricule;
		this.nom = nom;
		this.prenom = prenom;
		this.login = login;
		this.mdp = mdp;
		this.adresse = adresse;
		this.telephone = telephone;
		this.dateEntree = dateEntree;
		this.prime = prime;
		this.codeUnite = codeUnite;
		this.nomUnite = nomUnite;
	}

	public String getMatricule() { 
		return matricule; 
		}
	
	public void setMatricule(String matricule) { 
		this.matricule = matricule; 
		}

	public String getNom() { 
		return nom; 
		
	}
	public void setNom(String nom) { 
		this.nom = nom; 
		}

	public String getPrenom() { 
		return prenom; 
		}
	
	public void setPrenom(String prenom) { 
		this.prenom = prenom; 
		}

	public String getLogin() { 
		return login; 
		}
	
	public void setLogin(String login) { 
		this.login = login; 
		}

	public String getMdp() { 
		return mdp; 
		}
	
	public void setMdp(String mdp) { 
		this.mdp = mdp; 
		}

	public String getAdresse() { 
		return adresse; 
		}
	
	public void setAdresse(String adresse) { 
		this.adresse = adresse; 
		}

	public String getTelephone() { 
		return telephone; 
		}
	
	public void setTelephone(String telephone) { 
		this.telephone = telephone; 
		}

	public Date getDateEntree() { 
		return dateEntree; 
		}
	
	public void setDateEntree(Date dateEntree) { 
		this.dateEntree = dateEntree; 
		}

	public int getPrime() { 
		return prime; 
		}
	
	public void setPrime(int prime) { 
		this.prime = prime; 
		}

	public String getCodeUnite() { 
		return codeUnite; 
		}
	
	public void setCodeUnite(String codeUnite) { 
		this.codeUnite = codeUnite; 
		}

	public String getNomUnite() { 
		return nomUnite; 
		}
	
	public void setNomUnite(String nomUnite) { 
		this.nomUnite = nomUnite; 
		}

	public char[] getUneLocalite() {
		return null;
	}
}
