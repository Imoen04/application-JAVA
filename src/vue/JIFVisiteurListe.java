package vue;

import modele.Visiteur;
import modele.dao.VisiteurDao;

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
 * Liste des visiteurs (Matricule, Nom, Prenom). Un double-clic sur une ligne
 * ouvre directement la fiche ; on peut aussi saisir le matricule et cliquer sur le bouton.
 */
public class JIFVisiteurListe extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	protected JPanel panneauPrincipal;
	protected JScrollPane zoneDefilement;
	protected JPanel panneauSaisie;
	protected JTextField champMatricule;
	protected JButton boutonAfficherFiche;
	protected JTable tableau;
	protected MenuPrincipal fenetreContainer;

	public JIFVisiteurListe(MenuPrincipal uneFenetreContainer) {
		fenetreContainer = uneFenetreContainer;
		setTitle("Liste des Visiteurs");

		ArrayList<Visiteur> lesVisiteurs = VisiteurDao.retournerCollectionDesVisiteurs();

		String[] nomsColonnes = { "Matricule", "Nom", "Prénom" };
		DefaultTableModel modeleTableau = new DefaultTableModel(nomsColonnes, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int ligne, int colonne) {
				return false;
			}
		};
		for (Visiteur unVisiteur : lesVisiteurs) {
			modeleTableau.addRow(new Object[] { unVisiteur.getMatricule(), unVisiteur.getNom(),
					unVisiteur.getPrenom() });
		}
		tableau = new JTable(modeleTableau);

		// double-clic : on recupere le matricule (colonne 0) et on ouvre la fiche
		tableau.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent evenement) {
				if (evenement.getClickCount() == 2) {
					int ligne = tableau.rowAtPoint(evenement.getPoint());
					if (ligne >= 0) {
						String matricule = (String) tableau.getValueAt(ligne, 0);
						champMatricule.setText(matricule);
						ouvrirFiche(matricule);
					}
				}
			}
		});

		panneauPrincipal = new JPanel();
		zoneDefilement = new JScrollPane(tableau);
		zoneDefilement.setPreferredSize(new Dimension(400, 200));
		panneauPrincipal.add(zoneDefilement);

		panneauSaisie = new JPanel();
		champMatricule = new JTextField(12);
		boutonAfficherFiche = new JButton("Fiche Visiteurs détaillée");
		boutonAfficherFiche.addActionListener(this);
		panneauSaisie.add(new JLabel("Matricule"));
		panneauSaisie.add(champMatricule);
		panneauSaisie.add(boutonAfficherFiche);
		panneauPrincipal.add(panneauSaisie);

		Container contenu = getContentPane();
		contenu.add(panneauPrincipal);
	}

	/** Ouvre la fiche du visiteur dont on donne le matricule. */
	private void ouvrirFiche(String matricule) {
		Visiteur unVisiteur = VisiteurDao.rechercher(matricule.trim());
		if (unVisiteur != null) {
			fenetreContainer.ouvrirFenetre(new JIFVisiteurFiche(unVisiteur));
		} else {
			JOptionPane.showMessageDialog(this, "Matricule inconnu.", "Erreur", JOptionPane.WARNING_MESSAGE);
		}
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() == boutonAfficherFiche) {
			ouvrirFiche(champMatricule.getText());
		}
	}
}
