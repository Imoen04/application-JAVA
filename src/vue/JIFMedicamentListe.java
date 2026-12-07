package vue;

import modele.Medicament;
import modele.dao.MedicamentDao;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Liste des medicaments (Code, Nom, Famille). Un double-clic sur une ligne
 * ouvre directement la fiche ; on peut aussi saisir le code et cliquer sur le bouton.
 */
public class JIFMedicamentListe extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	protected JPanel panneauPrincipal;
	protected JScrollPane zoneDefilement;      // ajoute des barres de defilement au tableau
	protected JPanel panneauSaisie;            // zone "Code" + bouton, sous le tableau
	protected JTextField champCodeMedicament;
	protected JButton boutonAfficherFiche;
	protected JTable tableau;
	protected MenuPrincipal fenetreContainer;  // fenetre principale, pour pouvoir ouvrir la fiche

	public JIFMedicamentListe(MenuPrincipal uneFenetreContainer) {
		fenetreContainer = uneFenetreContainer;
		setTitle("Liste des médicaments");

		// recuperation des medicaments dans la base
		ArrayList<Medicament> lesMedicaments = MedicamentDao.retournerCollectionDesMedicaments();

		// construction du tableau : 3 colonnes, une ligne par medicament, cellules non modifiables
		String[] nomsColonnes = { "Code", "Nom", "Famille" };
		DefaultTableModel modeleTableau = new DefaultTableModel(nomsColonnes, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int ligne, int colonne) {
				return false;
			}
		};
		for (Medicament unMedicament : lesMedicaments) {
			modeleTableau.addRow(new Object[] { unMedicament.getDepotLegal(),
					unMedicament.getNomCommercial(), unMedicament.getLibelle() });
		}
		tableau = new JTable(modeleTableau);

		// double-clic : on recupere le code (colonne 0) de la ligne cliquee
		// et on ouvre directement la fiche du medicament
		tableau.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evenement) {
				if (evenement.getClickCount() == 2) {
					int ligne = tableau.rowAtPoint(evenement.getPoint());
					if (ligne >= 0) {
						String codeMedicament = (String) tableau.getValueAt(ligne, 0);
						champCodeMedicament.setText(codeMedicament);
						ouvrirFiche(codeMedicament);
					}
				}
			}
		});

		panneauPrincipal = new JPanel();
		zoneDefilement = new JScrollPane(tableau);
		zoneDefilement.setPreferredSize(new Dimension(400, 200));
		panneauPrincipal.add(zoneDefilement);

		panneauSaisie = new JPanel();
		champCodeMedicament = new JTextField(12);
		boutonAfficherFiche = new JButton("Fiche médicament détaillée");
		boutonAfficherFiche.addActionListener(this);
		panneauSaisie.add(new JLabel("Code"));
		panneauSaisie.add(champCodeMedicament);
		panneauSaisie.add(boutonAfficherFiche);
		panneauPrincipal.add(panneauSaisie);

		Container contenu = getContentPane();
		contenu.add(panneauPrincipal);
	}

	/** Ouvre la fiche du medicament dont on donne le depot legal. */
	private void ouvrirFiche(String codeMedicament) {
		Medicament unMedicament = MedicamentDao.rechercher(codeMedicament.trim());
		if (unMedicament != null) {
			fenetreContainer.ouvrirFenetre(new JIFMedicamentFiche(unMedicament));
		} else {
			JOptionPane.showMessageDialog(this, "Code médicament inconnu.",
					"Erreur", JOptionPane.WARNING_MESSAGE);
		}
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() == boutonAfficherFiche) {
			ouvrirFiche(champCodeMedicament.getText());
		}
	}
}
