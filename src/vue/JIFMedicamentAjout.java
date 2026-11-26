package vue;

import modele.dao.MedicamentDao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 * Ajout d'un medicament. Le libelle de la famille est affiche automatiquement
 * quand on quitte la zone "Code Famille".
 */
public class JIFMedicamentAjout extends JIFMedicament implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JButton JBajouter;

	public JIFMedicamentAjout() {
		super();
		setTitle("Ajout d'un médicament");
		setDefaultCloseOperation(HIDE_ON_CLOSE);

		JTlibelleFamille.setEditable(false);
		JTcodeFamille.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				String lib = MedicamentDao.libelleFamille(JTcodeFamille.getText().trim());
				JTlibelleFamille.setText(lib == null ? "" : lib);
			}
		});

		JBajouter = new JButton("AJOUTER");
		JBajouter.addActionListener(this);
		pBoutons.add(JBajouter);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() != JBajouter) return;

		String depot = JTdepotLegal.getText().trim();
		String nom = JTnomCommercial.getText().trim();
		String codeFam = JTcodeFamille.getText().trim();

		if (depot.isEmpty() || nom.isEmpty() || codeFam.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"Dépôt légal, nom commercial et code famille sont obligatoires.",
					"Champs manquants", JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (MedicamentDao.libelleFamille(codeFam) == null) {
			JOptionPane.showMessageDialog(this, "Code famille inconnu : " + codeFam,
					"Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if (MedicamentDao.rechercher(depot) != null) {
			JOptionPane.showMessageDialog(this, "Ce dépôt légal existe déjà.",
					"Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		}

		int n = MedicamentDao.ajouter(depot, nom, codeFam,
				JTcomposition.getText().trim(),
				JTeffets.getText().trim(),
				JTcontreIndic.getText().trim());

		if (n == 1) {
			JOptionPane.showMessageDialog(this, "Médicament ajouté.");
			viderText();
		} else {
			JOptionPane.showMessageDialog(this, "Échec de l'ajout.",
					"Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}
}
