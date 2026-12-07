package vue;

import modele.Medicament;
import modele.dao.MedicamentDao;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Medicaments d'une famille : on choisit la famille dans un menu deroulant
 * et le tableau se remplit tout de suite avec les medicaments de cette famille.
 */
public class JIFMedicamentParFamille extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JComboBox<String> menuFamilles;           // le menu deroulant (texte affiche : "CODE - libelle")
	private ArrayList<String> codesFamilles;          // codes des familles, dans le meme ordre que le menu
	private JButton boutonFermer;
	private DefaultTableModel modeleTableau;          // les donnees du tableau (on y ajoute/supprime des lignes)
	private JTable tableau;

	public JIFMedicamentParFamille() {
		setTitle("Médicament par famille");

		// remplissage du menu deroulant avec les familles de la base
		menuFamilles = new JComboBox<String>();
		codesFamilles = new ArrayList<String>();
		menuFamilles.addItem("-- Choisir une famille --");   // premier choix : aucune famille
		codesFamilles.add("");
		for (String[] uneFamille : MedicamentDao.retournerFamilles()) {
			codesFamilles.add(uneFamille[0]);
			menuFamilles.addItem(uneFamille[0] + " - " + uneFamille[1]);
		}
		// largeur fixe : sinon le menu prend la largeur du libelle le plus long et deborde de la fenetre
		menuFamilles.setPreferredSize(new Dimension(300, 25));
		menuFamilles.addActionListener(this);   // declenche actionPerformed a chaque choix

		// partie haute : "Famille" + menu deroulant
		JPanel panneauHaut = new JPanel();
		panneauHaut.add(new JLabel("Famille"));
		panneauHaut.add(menuFamilles);

		// partie centrale : le tableau (vide au depart), cellules non modifiables
		String[] nomsColonnes = { "Dépôt légal", "Nom commercial", "Composition", "Effets", "Contre indications" };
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

		// partie basse : bouton FERMER
		boutonFermer = new JButton("FERMER");
		boutonFermer.addActionListener(this);
		JPanel panneauBas = new JPanel();
		panneauBas.add(boutonFermer);

		getContentPane().add(panneauHaut, BorderLayout.NORTH);
		getContentPane().add(zoneDefilement, BorderLayout.CENTER);
		getContentPane().add(panneauBas, BorderLayout.SOUTH);
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		Object source = evenement.getSource();
		if (source == boutonFermer) {
			dispose();
		} else if (source == menuFamilles) {
			modeleTableau.setRowCount(0);   // on vide le tableau avant de le remplir
			// la position choisie dans le menu = la position du code dans codesFamilles
			String codeFamille = codesFamilles.get(menuFamilles.getSelectedIndex());
			if (codeFamille.isEmpty()) {
				return;   // "-- Choisir une famille --" : tableau laisse vide
			}
			ArrayList<Medicament> lesMedicaments = MedicamentDao.retournerMedicamentsParFamille(codeFamille);
			for (Medicament unMedicament : lesMedicaments) {
				modeleTableau.addRow(new Object[] { unMedicament.getDepotLegal(), unMedicament.getNomCommercial(),
						unMedicament.getComposition(), unMedicament.getEffets(), unMedicament.getContreIndic() });
			}
		}
	}
}
