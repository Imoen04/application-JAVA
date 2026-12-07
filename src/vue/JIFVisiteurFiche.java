package vue;

import modele.Visiteur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

/**
 * Fiche d'un visiteur (lecture seule) avec bouton FERMER.
 */
public class JIFVisiteurFiche extends JIFVisiteur implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JButton boutonFermer;

	public JIFVisiteurFiche(Visiteur unVisiteur) {
		super(false);   // false : pas de login ni de mot de passe dans la fiche
		setTitle("Fiche Visiteur");
		remplirText(unVisiteur);

		// fiche en consultation : on interdit la modification des champs
		champMatricule.setEditable(false);
		champNom.setEditable(false);
		champPrenom.setEditable(false);
		champTelephone.setEditable(false);
		champAdresse.setEditable(false);
		champDateEntree.setEditable(false);
		champPrime.setEditable(false);
		champCodeUnite.setEditable(false);
		champNomUnite.setEditable(false);

		boutonFermer = new JButton("FERMER");
		boutonFermer.addActionListener(this);
		panneauBoutons.add(boutonFermer);
	}

	@Override
	public void actionPerformed(ActionEvent evenement) {
		if (evenement.getSource() == boutonFermer) {
			dispose();
		}
	}
}
