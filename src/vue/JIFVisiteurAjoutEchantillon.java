package vue;

import modele.Medicament;
import modele.Visiteur;
import modele.dao.MedicamentDao;
import modele.dao.VisiteurDao;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Ajout d'echantillons au stock d'un visiteur : on choisit le visiteur et le medicament
 * dans des menus deroulants, on saisit la quantite, puis "Ajouter quantite".
 * Si le visiteur a deja cet echantillon, la quantite s'ajoute a son stock ; sinon une ligne est creee.
 */
public class JIFVisiteurAjoutEchantillon extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> menuVisiteurs;
	private ArrayList<String> matriculesVisiteurs;   // dans le meme ordre que menuVisiteurs
	private JComboBox<String> menuMedicaments;
	private ArrayList<String> depotsLegaux;          // dans le meme ordre que menuMedicaments
	private JTextField champQuantite;
	private JButton boutonAjouterQuantite;

	public JIFVisiteurAjoutEchantillon() {
		setTitle("Ajout échantillons pour un visiteur");

		// menu des visiteurs
		menuVisiteurs = new JComboBox<String>();
		matriculesVisiteurs = new ArrayList<String>();
		menuVisiteurs.addItem("-- Choisir un visiteur --");
		matriculesVisiteurs.add("");
		for (Visiteur unVisiteur : VisiteurDao.retournerCollectionDesVisiteurs()) {
			matriculesVisiteurs.add(unVisiteur.getMatricule());
			menuVisiteurs.addItem(unVisiteur.getMatricule() + " - " + unVisiteur.getPrenom() + " " + unVisiteur.getNom());
		}
		menuVisiteurs.setPreferredSize(new Dimension(280, 25));

		// menu des medicaments
		menuMedicaments = new JComboBox<String>();
		depotsLegaux = new ArrayList<String>();
		menuMedicaments.addItem("-- Choisir un médicament --");
		depotsLegaux.add("");
		for (Medicament unMedicament : MedicamentDao.retournerCollectionDesMedicaments()) {
			depotsLegaux.add(unMedicament.getDepotLegal());
			menuMedicaments.addItem(unMedicament.getDepotLegal() + " - " + unMedicament.getNomCommercial());
		}
		menuMedicaments.setPreferredSize(new Dimension(280, 25));

		champQuantite = new JTextField(10);
		boutonAjouterQuantite = new JButton("Ajouter quantité");
		boutonAjouterQuantite.addActionListener(this);

		// mise en page : 3 lignes "etiquette + champ", puis le bouton
		JPanel panneau = new JPanel(new GridBagLayout());
		ajouterLigne(panneau, "Code visiteur", menuVisiteurs, 0);
		ajouterLigne(panneau, "Dépôt légal", menuMedicaments, 1);
		ajouterLigne(panneau, "Quantité", champQuantite, 2);

		GridBagConstraints contraintes = new GridBagConstraints();
		contraintes.gridx = 1;
		contraintes.gridy = 3;
		contraintes.anchor = GridBagConstraints.WEST;
		contraintes.insets = new Insets(10, 5, 5, 5);
		panneau.add(boutonAjouterQuantite, contraintes);

		getContentPane().add(panneau);
	}

	private void ajouterLigne(JPanel panneau, String texteEtiquette, java.awt.Component champ, int numeroLigne) {
		GridBagConstraints contraintes = new GridBagConstraints();
		contraintes.gridy = numeroLigne;
		contraintes.insets = new Insets(5, 5, 5, 5);
		contraintes.anchor = GridBagConstraints.WEST;
		contraintes.gridx = 0;
		panneau.add(new JLabel(texteEtiquette), contraintes);
		contraintes.gridx = 1;
		panneau.add(champ, contraintes);
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() != boutonAjouterQuantite) return;

		// la position choisie dans chaque menu = la position dans la liste de codes correspondante
		String matricule = matriculesVisiteurs.get(menuVisiteurs.getSelectedIndex());
		String depotLegal = depotsLegaux.get(menuMedicaments.getSelectedIndex());

		if (matricule.isEmpty() || depotLegal.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Choisissez un visiteur et un médicament.",
					"Champs manquants", JOptionPane.WARNING_MESSAGE);
			return;
		}
		int quantite;
		try {
			quantite = Integer.parseInt(champQuantite.getText().trim());
		} catch (NumberFormatException e) {
			quantite = 0;
		}
		if (quantite <= 0) {
			JOptionPane.showMessageDialog(this, "La quantité doit être un nombre entier positif.",
					"Erreur", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (VisiteurDao.ajouterQuantite(matricule, depotLegal, quantite) == 1) {
			JOptionPane.showMessageDialog(this, "Stock mis à jour.");
			champQuantite.setText("");
		} else {
			JOptionPane.showMessageDialog(this, "Échec de la mise à jour du stock.",
					"Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}
}
