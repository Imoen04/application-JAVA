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

	private JButton boutonAjouter;

	public JIFMedicamentAjout() {
		super();
		setTitle("Ajout d'un médicament");
		setDefaultCloseOperation(HIDE_ON_CLOSE);

		// le libelle est calcule automatiquement, l'utilisateur ne le saisit pas
		champLibelleFamille.setEditable(false);
		champCodeFamille.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent evenement) {   // appele quand on quitte le champ
				String libelleFamille = MedicamentDao.libelleFamille(champCodeFamille.getText().trim());
				champLibelleFamille.setText(libelleFamille == null ? "" : libelleFamille);
			}
		});

		boutonAjouter = new JButton("AJOUTER");
		boutonAjouter.addActionListener(this);
		panneauBoutons.add(boutonAjouter);
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() != boutonAjouter) return;

		String depotLegal = champDepotLegal.getText().trim();
		String nomCommercial = champNomCommercial.getText().trim();
		String codeFamille = champCodeFamille.getText().trim();

		// 1) champs obligatoires
		if (depotLegal.isEmpty() || nomCommercial.isEmpty() || codeFamille.isEmpty()) {
			JOptionPane.showMessageDialog(this,
					"Dépôt légal, nom commercial et code famille sont obligatoires.",
					"Champs manquants", JOptionPane.WARNING_MESSAGE);
			return;
		}
		// 2) la famille doit exister
		if (MedicamentDao.libelleFamille(codeFamille) == null) {
			JOptionPane.showMessageDialog(this, "Code famille inconnu : " + codeFamille,
					"Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		}
		// 3) le depot legal ne doit pas deja exister
		if (MedicamentDao.rechercher(depotLegal) != null) {
			JOptionPane.showMessageDialog(this, "Ce dépôt légal existe déjà.",
					"Erreur", JOptionPane.ERROR_MESSAGE);
			return;
		}

		int nbLignesInserees = MedicamentDao.ajouter(depotLegal, nomCommercial, codeFamille,
				zoneComposition.getText().trim(),
				zoneEffets.getText().trim(),
				zoneContreIndic.getText().trim());

		if (nbLignesInserees == 1) {
			JOptionPane.showMessageDialog(this, "Médicament ajouté.");
			viderText();
		} else {
			JOptionPane.showMessageDialog(this, "Échec de l'ajout.",
					"Erreur", JOptionPane.ERROR_MESSAGE);
		}
	}
}
