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
 * place le code dans la zone de saisie ; le bouton ouvre la fiche detaillee.
 */
public class JIFMedicamentListe extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pSaisie;
	protected JTextField JTcodeMedicament;
	protected JButton JBafficherFiche;
	protected JTable table;
	protected MenuPrincipal fenetreContainer;

	public JIFMedicamentListe(MenuPrincipal uneFenetreContainer) {
		fenetreContainer = uneFenetreContainer;
		setTitle("Liste des médicaments");

		ArrayList<Medicament> lesMedicaments = MedicamentDao.retournerCollectionDesMedicaments();

		String[] columnNames = { "Code", "Nom", "Famille" };
		DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int col) {
				return false;
			}
		};
		for (Medicament m : lesMedicaments) {
			model.addRow(new Object[] { m.getDepotLegal(), m.getNomCommercial(),
					m.getLibelle() });
		}
		table = new JTable(model);

		// double-clic : on recupere le code (colonne 0) de la ligne cliquee
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int row = table.getSelectedRow();
					if (row >= 0) {
						JTcodeMedicament.setText((String) table.getValueAt(row, 0));
					}
				}
			}
		});

		p = new JPanel();
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(400, 200));
		p.add(scrollPane);

		pSaisie = new JPanel();
		JTcodeMedicament = new JTextField(12);
		JBafficherFiche = new JButton("Fiche médicament détaillée");
		JBafficherFiche.addActionListener(this);
		pSaisie.add(new JLabel("Code"));
		pSaisie.add(JTcodeMedicament);
		pSaisie.add(JBafficherFiche);
		p.add(pSaisie);

		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == JBafficherFiche) {
			Medicament m = MedicamentDao.rechercher(JTcodeMedicament.getText().trim());
			if (m != null) {
				fenetreContainer.ouvrirFenetre(new JIFMedicamentFiche(m));
			} else {
				JOptionPane.showMessageDialog(this, "Code médicament inconnu.",
						"Erreur", JOptionPane.WARNING_MESSAGE);
			}
		}
	}
}
