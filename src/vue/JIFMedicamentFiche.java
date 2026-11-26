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

	private JButton JBfermer;

	public JIFMedicamentFiche(Medicament unMedicament) {
		super();
		setTitle("Fiche médicament");
		remplirText(unMedicament);

		JTdepotLegal.setEditable(false);
		JTnomCommercial.setEditable(false);
		JTcomposition.setEditable(false);
		JTeffets.setEditable(false);
		JTcontreIndic.setEditable(false);
		JTcodeFamille.setEditable(false);
		JTlibelleFamille.setEditable(false);

		JBfermer = new JButton("FERMER");
		JBfermer.addActionListener(this);
		pBoutons.add(JBfermer);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == JBfermer) {
			dispose();
		}
	}
}
