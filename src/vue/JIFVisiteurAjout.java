package vue;

import modele.Visiteur;
import modele.dao.VisiteurDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.text.SimpleDateFormat;

import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 * Ajout d'un visiteur. Le mot de passe est masque et doit faire au moins 8 caracteres.
 */
public class JIFVisiteurAjout extends JIFVisiteur implements ActionListener {

	private static final long serialVersionUID = 1L;

	private static final int LONGUEUR_MIN_MOT_DE_PASSE = 8;

	private JButton boutonAjouter;

	public JIFVisiteurAjout() {
		super(true);   // true : on affiche le login et le mot de passe
		setTitle("Ajout d'un Visiteur");
		setDefaultCloseOperation(HIDE_ON_CLOSE);

		boutonAjouter = new JButton("Ajouter");
		boutonAjouter.addActionListener(this);
		panneauBoutons.add(boutonAjouter);
	}

	/** Affiche un message d'erreur dans une petite boite de dialogue. */
	private void afficherErreur(String message) {
		JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.WARNING_MESSAGE);
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() != boutonAjouter) return;

		String matricule = champMatricule.getText().trim();
		String nom = champNom.getText().trim();
		String prenom = champPrenom.getText().trim();
		String login = champLogin.getText().trim();
		String motDePasse = new String(champMotDePasse.getPassword());   // getPassword() donne un tableau de caracteres

		// 1) champs obligatoires
		if (matricule.isEmpty() || nom.isEmpty() || prenom.isEmpty() || login.isEmpty() || motDePasse.isEmpty()) {
			afficherErreur("Matricule, nom, prénom, login et mot de passe sont obligatoires.");
			return;
		}
		// 2) mot de passe assez long
		if (motDePasse.length() < LONGUEUR_MIN_MOT_DE_PASSE) {
			afficherErreur("Le mot de passe doit contenir au moins " + LONGUEUR_MIN_MOT_DE_PASSE + " caractères.");
			return;
		}
		// 3) la prime, si elle est saisie, doit etre un nombre entier
		int prime = 0;
		String textePrime = champPrime.getText().trim();
		if (!textePrime.isEmpty()) {
			try {
				prime = Integer.parseInt(textePrime);
			} catch (NumberFormatException e) {
				afficherErreur("La prime doit être un nombre entier.");
				return;
			}
		}
		// 4) la date d'entree, si elle est saisie, doit etre au format jj/mm/aaaa
		Date dateEntree = null;
		String texteDate = champDateEntree.getText().trim();
		if (!texteDate.isEmpty()) {
			try {
				SimpleDateFormat format = new SimpleDateFormat(FORMAT_DATE);
				format.setLenient(false);   // refuse les dates impossibles comme 32/13/2024
				dateEntree = new Date(format.parse(texteDate).getTime());
			} catch (java.text.ParseException e) {
				afficherErreur("La date d'entrée doit être au format jj/mm/aaaa.");
				return;
			}
		}
		// 5) le matricule ne doit pas deja exister
		if (VisiteurDao.rechercher(matricule) != null) {
			afficherErreur("Ce matricule existe déjà.");
			return;
		}

		Visiteur unVisiteur = new Visiteur(matricule, nom, prenom, login, motDePasse,
				champAdresse.getText().trim(), champTelephone.getText().trim(), dateEntree, prime,
				champCodeUnite.getText().trim(), champNomUnite.getText().trim());

		if (VisiteurDao.ajouter(unVisiteur) == 1) {
			JOptionPane.showMessageDialog(this, "Visiteur ajouté.");
			viderText();
		} else {
			afficherErreur("Échec de l'ajout.");
		}
	}
}
