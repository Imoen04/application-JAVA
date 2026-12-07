package vue;

import modele.Medicament;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

/**
 * Fiche detaillee d'un medicament (lecture seule) avec bouton FERMER.
 */
public class JIFMedicamentFiche extends JIFMedicament implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JButton boutonFermer;

	public JIFMedicamentFiche(Medicament unMedicament) {
		super();
		setTitle("Fiche médicament");
		remplirText(unMedicament);

		// fiche en consultation : on interdit la modification des champs
		champDepotLegal.setEditable(false);
		champNomCommercial.setEditable(false);
		zoneComposition.setEditable(false);
		zoneEffets.setEditable(false);
		zoneContreIndic.setEditable(false);
		champCodeFamille.setEditable(false);
		champLibelleFamille.setEditable(false);

		boutonFermer = new JButton("FERMER");
		boutonFermer.addActionListener(this);   // "this" ecoutera les clics sur le bouton
		panneauBoutons.add(boutonFermer);
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() == boutonFermer) {
			dispose();   // ferme et libere la fenetre
		}
	}
}
