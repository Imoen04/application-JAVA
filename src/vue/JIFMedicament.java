package vue;

import modele.Medicament;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Fenetre de base pour la fiche d'un medicament (meme principe que JIFMedecin).
 * Les textes longs (composition, effets, contre-indications) sont dans des
 * zones multi-lignes avec retour automatique, pour rester dans la fenetre.
 */
public class JIFMedicament extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	protected JPanel panneauPrincipal;   // contient tout
	protected JPanel panneauTexte;       // les etiquettes et les champs
	protected JPanel panneauBoutons;     // les boutons en bas (rempli par les classes filles)

	protected JLabel etiquetteDepotLegal, etiquetteNomCommercial, etiquetteComposition, etiquetteEffets,
			etiquetteContreIndic, etiquetteCodeFamille, etiquetteLibelleFamille;
	protected JTextField champDepotLegal, champNomCommercial, champCodeFamille, champLibelleFamille;
	protected JTextArea zoneComposition, zoneEffets, zoneContreIndic;

	public JIFMedicament() {
		panneauPrincipal = new JPanel(new BorderLayout());
		panneauBoutons = new JPanel();
		panneauTexte = new JPanel(new GridBagLayout());

		etiquetteDepotLegal = new JLabel("Dépôt légal");
		etiquetteNomCommercial = new JLabel("Nom commercial");
		etiquetteComposition = new JLabel("Composition");
		etiquetteEffets = new JLabel("Effets");
		etiquetteContreIndic = new JLabel("Contre indications");
		etiquetteCodeFamille = new JLabel("Code Famille");
		etiquetteLibelleFamille = new JLabel("Libellé famille");

		champDepotLegal = new JTextField(15);
		champNomCommercial = new JTextField(15);
		champCodeFamille = new JTextField(15);
		champLibelleFamille = new JTextField(15);
		zoneComposition = creerZoneTexte();
		zoneEffets = creerZoneTexte();
		zoneContreIndic = creerZoneTexte();

		// on ajoute les lignes de haut en bas : etiquette a gauche, champ a droite
		int numeroLigne = 0;
		ajouterLigne(etiquetteDepotLegal, champDepotLegal, numeroLigne++, false);
		ajouterLigne(etiquetteNomCommercial, champNomCommercial, numeroLigne++, false);
		ajouterLigne(etiquetteComposition, new JScrollPane(zoneComposition), numeroLigne++, true);
		ajouterLigne(etiquetteEffets, new JScrollPane(zoneEffets), numeroLigne++, true);
		ajouterLigne(etiquetteContreIndic, new JScrollPane(zoneContreIndic), numeroLigne++, true);
		ajouterLigne(etiquetteCodeFamille, champCodeFamille, numeroLigne++, false);
		ajouterLigne(etiquetteLibelleFamille, champLibelleFamille, numeroLigne++, false);

		panneauPrincipal.add(panneauTexte, BorderLayout.CENTER);
		panneauPrincipal.add(panneauBoutons, BorderLayout.SOUTH);
		Container contenu = getContentPane();
		contenu.add(panneauPrincipal);
	}

	/** Cree une zone de texte de 3 lignes avec retour automatique a la ligne. */
	private JTextArea creerZoneTexte() {
		JTextArea zoneTexte = new JTextArea(3, 15);
		zoneTexte.setLineWrap(true);
		zoneTexte.setWrapStyleWord(true);
		zoneTexte.setFont(champNomCommercial.getFont());
		return zoneTexte;
	}

	/**
	 * Place une etiquette (colonne 0) et un composant (colonne 1) sur une ligne.
	 * Si "extensible" est vrai, la ligne grandit aussi en hauteur avec la fenetre.
	 */
	private void ajouterLigne(JLabel etiquette, Component composant, int numeroLigne, boolean extensible) {
		GridBagConstraints contraintes = new GridBagConstraints();
		contraintes.insets = new Insets(2, 5, 2, 5);
		contraintes.gridy = numeroLigne;

		contraintes.gridx = 0;
		contraintes.anchor = GridBagConstraints.NORTHWEST;
		contraintes.weightx = 0;
		panneauTexte.add(etiquette, contraintes);

		contraintes.gridx = 1;
		contraintes.weightx = 1;
		contraintes.fill = extensible ? GridBagConstraints.BOTH : GridBagConstraints.HORIZONTAL;
		contraintes.weighty = extensible ? 1 : 0;
		panneauTexte.add(composant, contraintes);
	}

	/** Remplit les champs a partir d'un medicament. */
	public void remplirText(Medicament unMedicament) {
		champDepotLegal.setText(unMedicament.getDepotLegal());
		champNomCommercial.setText(unMedicament.getNomCommercial());
		zoneComposition.setText(unMedicament.getComposition());
		zoneEffets.setText(unMedicament.getEffets());
		zoneContreIndic.setText(unMedicament.getContreIndic());
		champCodeFamille.setText(unMedicament.getCode());
		champLibelleFamille.setText(unMedicament.getLibelle());
		// on remet l'affichage au debut des textes longs
		zoneComposition.setCaretPosition(0);
		zoneEffets.setCaretPosition(0);
		zoneContreIndic.setCaretPosition(0);
	}

	/** Vide tous les champs. */
	public void viderText() {
		champDepotLegal.setText("");
		champNomCommercial.setText("");
		zoneComposition.setText("");
		zoneEffets.setText("");
		zoneContreIndic.setText("");
		champCodeFamille.setText("");
		champLibelleFamille.setText("");
	}
}
