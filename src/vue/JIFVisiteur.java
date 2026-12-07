package vue;

import modele.Visiteur;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.SimpleDateFormat;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Fenetre de base pour un visiteur (fiche et ajout).
 * Si "avecIdentifiants" est vrai (cas de l'ajout), on affiche aussi le login et le mot de passe.
 */
public class JIFVisiteur extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	// format d'affichage et de saisie des dates : 25/12/2024
	protected static final String FORMAT_DATE = "dd/MM/yyyy";

	protected JPanel panneauPrincipal;
	protected JPanel panneauTexte;
	protected JPanel panneauBoutons;   // rempli par les classes filles

	protected JTextField champMatricule, champNom, champPrenom, champLogin, champTelephone,
			champAdresse, champDateEntree, champPrime, champCodeUnite, champNomUnite;
	protected JPasswordField champMotDePasse;   // mot de passe masque (etoiles)

	public JIFVisiteur(boolean avecIdentifiants) {
		panneauPrincipal = new JPanel(new BorderLayout());
		panneauBoutons = new JPanel();
		panneauTexte = new JPanel(new GridBagLayout());

		champMatricule = new JTextField(15);
		champNom = new JTextField(15);
		champPrenom = new JTextField(15);
		champLogin = new JTextField(15);
		champMotDePasse = new JPasswordField(15);
		champTelephone = new JTextField(15);
		champAdresse = new JTextField(15);
		champDateEntree = new JTextField(15);
		champPrime = new JTextField(15);
		champCodeUnite = new JTextField(15);
		champNomUnite = new JTextField(15);

		// les lignes sont ajoutees de haut en bas, dans l'ordre de la maquette
		int numeroLigne = 0;
		ajouterLigne("Matricule", champMatricule, numeroLigne++);
		ajouterLigne("Nom", champNom, numeroLigne++);
		ajouterLigne("Prénom", champPrenom, numeroLigne++);
		if (avecIdentifiants) {
			ajouterLigne("Login", champLogin, numeroLigne++);
			ajouterLigne("Mot de passe", champMotDePasse, numeroLigne++);
		}
		ajouterLigne("Téléphone", champTelephone, numeroLigne++);
		ajouterLigne("Adresse", champAdresse, numeroLigne++);
		ajouterLigne("Date entrée", champDateEntree, numeroLigne++);
		ajouterLigne("Prime", champPrime, numeroLigne++);
		ajouterLigne("Code Unité", champCodeUnite, numeroLigne++);
		ajouterLigne("Nom Unité", champNomUnite, numeroLigne++);

		panneauPrincipal.add(panneauTexte, BorderLayout.CENTER);
		panneauPrincipal.add(panneauBoutons, BorderLayout.SOUTH);
		Container contenu = getContentPane();
		contenu.add(panneauPrincipal);
	}

	/** Place une etiquette (colonne 0) et un champ (colonne 1) sur une ligne. */
	private void ajouterLigne(String texteEtiquette, Component champ, int numeroLigne) {
		GridBagConstraints contraintes = new GridBagConstraints();
		contraintes.insets = new Insets(1, 5, 1, 5);
		contraintes.gridy = numeroLigne;

		contraintes.gridx = 0;
		contraintes.anchor = GridBagConstraints.WEST;
		panneauTexte.add(new JLabel(texteEtiquette), contraintes);

		contraintes.gridx = 1;
		contraintes.weightx = 1;
		contraintes.fill = GridBagConstraints.HORIZONTAL;
		panneauTexte.add(champ, contraintes);
	}

	/** Remplit les champs a partir d'un visiteur (login et mot de passe ne sont jamais affiches). */
	public void remplirText(Visiteur unVisiteur) {
		champMatricule.setText(unVisiteur.getMatricule());
		champNom.setText(unVisiteur.getNom());
		champPrenom.setText(unVisiteur.getPrenom());
		champTelephone.setText(unVisiteur.getTelephone());
		champAdresse.setText(unVisiteur.getAdresse());
		if (unVisiteur.getDateEntree() != null) {
			champDateEntree.setText(new SimpleDateFormat(FORMAT_DATE).format(unVisiteur.getDateEntree()));
		} else {
			champDateEntree.setText("");
		}
		champPrime.setText(String.valueOf(unVisiteur.getPrime()));
		champCodeUnite.setText(unVisiteur.getCodeUnite());
		champNomUnite.setText(unVisiteur.getNomUnite());
	}

	/** Vide tous les champs. */
	public void viderText() {
		champMatricule.setText("");
		champNom.setText("");
		champPrenom.setText("");
		champLogin.setText("");
		champMotDePasse.setText("");
		champTelephone.setText("");
		champAdresse.setText("");
		champDateEntree.setText("");
		champPrime.setText("");
		champCodeUnite.setText("");
		champNomUnite.setText("");
	}
}
