package vue;

import modele.dao.MedicamentDao;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modele.Medicament;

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
 * Medicaments d'une famille : on saisit le code famille puis Entree
 * (ou on clique sur "Rechercher") pour remplir le tableau.
 */
public class JIFMedicamentParFamille extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JTextField JTfamille;
	private JButton JBrechercher;
	private JButton JBfermer;
	private DefaultTableModel model;
	private JTable table;

	public JIFMedicamentParFamille() {
		setTitle("Médicament par famille");

		JTfamille = new JTextField(12);
		JTfamille.addActionListener(this);          // touche Entree
		JBrechercher = new JButton("Rechercher");
		JBrechercher.addActionListener(this);

		JPanel pHaut = new JPanel();
		pHaut.add(new JLabel("Famille"));
		pHaut.add(JTfamille);
		pHaut.add(JBrechercher);

		String[] colonnes = { "Dépôt légal", "Nom commercial", "Composition", "Effets", "Contre indications" };
		model = new DefaultTableModel(colonnes, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int row, int col) {
				return false;
			}
		};
		table = new JTable(model);
		JScrollPane scroll = new JScrollPane(table);
		scroll.setPreferredSize(new Dimension(440, 200));

		JBfermer = new JButton("FERMER");
		JBfermer.addActionListener(this);
		JPanel pBas = new JPanel();
		pBas.add(JBfermer);

		getContentPane().add(pHaut, BorderLayout.NORTH);
		getContentPane().add(scroll, BorderLayout.CENTER);
		getContentPane().add(pBas, BorderLayout.SOUTH);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		if (source == JBfermer) {
			dispose();
		} else if (source == JBrechercher || source == JTfamille) {
			String code = JTfamille.getText().trim();
			model.setRowCount(0);
			if (MedicamentDao.libelleFamille(code) == null) {
				JOptionPane.showMessageDialog(this, "Code famille inconnu : " + code,
						"Erreur", JOptionPane.WARNING_MESSAGE);
				return;
			}
			ArrayList<Medicament> lesMedicaments = MedicamentDao.retournerMedicamentsParFamille(code);
			for (Medicament m : lesMedicaments) {
				model.addRow(new Object[] { m.getDepotLegal(), m.getNomCommercial(),
						m.getComposition(), m.getEffets(), m.getContreIndic() });
			}
		}
	}
}
