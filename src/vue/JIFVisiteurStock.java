package vue;

import modele.Visiteur;
import modele.dao.VisiteurDao;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Stock d'echantillons d'un visiteur : on choisit le visiteur dans un menu deroulant
 * et le tableau (Code, Nom, Stock) se remplit tout de suite.
 */
public class JIFVisiteurStock extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> menuVisiteurs;       // texte affiche : "matricule - prenom nom"
	private ArrayList<String> matriculesVisiteurs; // matricules, dans le meme ordre que le menu
	private DefaultTableModel modeleTableau;
	private JTable tableau;

	public JIFVisiteurStock() {
		setTitle("Stock echantillon pour un visiteur");

		// remplissage du menu deroulant avec les visiteurs de la base
		menuVisiteurs = new JComboBox<String>();
		matriculesVisiteurs = new ArrayList<String>();
		menuVisiteurs.addItem("-- Choisir un visiteur --");
		matriculesVisiteurs.add("");
		for (Visiteur unVisiteur : VisiteurDao.retournerCollectionDesVisiteurs()) {
			matriculesVisiteurs.add(unVisiteur.getMatricule());
			menuVisiteurs.addItem(unVisiteur.getMatricule() + " - " + unVisiteur.getPrenom() + " " + unVisiteur.getNom());
		}
		menuVisiteurs.setPreferredSize(new Dimension(300, 25));
		menuVisiteurs.addActionListener(this);

		JPanel panneauHaut = new JPanel();
		panneauHaut.add(new JLabel("Code visiteur"));
		panneauHaut.add(menuVisiteurs);

		String[] nomsColonnes = { "Code", "Nom", "Stock" };
		modeleTableau = new DefaultTableModel(nomsColonnes, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int ligne, int colonne) {
				return false;
			}
		};
		tableau = new JTable(modeleTableau);
		JScrollPane zoneDefilement = new JScrollPane(tableau);
		zoneDefilement.setPreferredSize(new Dimension(440, 200));

		getContentPane().add(panneauHaut, BorderLayout.NORTH);
		getContentPane().add(zoneDefilement, BorderLayout.CENTER);
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() == menuVisiteurs) {
			modeleTableau.setRowCount(0);   // on vide le tableau avant de le remplir
			String matricule = matriculesVisiteurs.get(menuVisiteurs.getSelectedIndex());
			if (matricule.isEmpty()) {
				return;
			}
			for (String[] uneLigneDeStock : VisiteurDao.retournerStockVisiteur(matricule)) {
				modeleTableau.addRow(uneLigneDeStock);   // {depot legal, nom commercial, quantite}
			}
		}
	}
}
