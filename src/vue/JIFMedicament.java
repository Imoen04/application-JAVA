package vue;

import modele.Medicament;

import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Fenetre de base pour la fiche d'un medicament (meme principe que JIFMedecin).
 */
public class JIFMedicament extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	protected JPanel p;
	protected JPanel pTexte;
	protected JPanel pBoutons;

	protected JLabel JLdepotLegal, JLnomCommercial, JLcomposition, JLeffets,
			JLcontreIndic, JLcodeFamille, JLlibelleFamille;
	protected JTextField JTdepotLegal, JTnomCommercial, JTcomposition, JTeffets,
			JTcontreIndic, JTcodeFamille, JTlibelleFamille;

	public JIFMedicament() {
		p = new JPanel();
		pBoutons = new JPanel();
		pTexte = new JPanel(new GridLayout(7, 2));

		JLdepotLegal = new JLabel("Dépôt légal");
		JLnomCommercial = new JLabel("Nom commercial");
		JLcomposition = new JLabel("Composition");
		JLeffets = new JLabel("Effets");
		JLcontreIndic = new JLabel("Contre indications");
		JLcodeFamille = new JLabel("Code Famille");
		JLlibelleFamille = new JLabel("Libellé famille");

		JTdepotLegal = new JTextField(20);
		JTnomCommercial = new JTextField();
		JTcomposition = new JTextField();
		JTeffets = new JTextField();
		JTcontreIndic = new JTextField();
		JTcodeFamille = new JTextField();
		JTlibelleFamille = new JTextField();

		pTexte.add(JLdepotLegal);     pTexte.add(JTdepotLegal);
		pTexte.add(JLnomCommercial);  pTexte.add(JTnomCommercial);
		pTexte.add(JLcomposition);    pTexte.add(JTcomposition);
		pTexte.add(JLeffets);         pTexte.add(JTeffets);
		pTexte.add(JLcontreIndic);    pTexte.add(JTcontreIndic);
		pTexte.add(JLcodeFamille);    pTexte.add(JTcodeFamille);
		pTexte.add(JLlibelleFamille); pTexte.add(JTlibelleFamille);

		p.add(pTexte);
		p.add(pBoutons);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/** Remplit les zones de texte a partir d'un medicament. */
	public void remplirText(Medicament m) {
		JTdepotLegal.setText(m.getDepotLegal());
		JTnomCommercial.setText(m.getNomCommercial());
		JTcomposition.setText(m.getComposition());
		JTeffets.setText(m.getEffets());
		JTcontreIndic.setText(m.getContreIndic());
		JTcodeFamille.setText(m.getCode());
		JTlibelleFamille.setText(m.getLibelle());
	}

	public void viderText() {
		JTdepotLegal.setText("");
		JTnomCommercial.setText("");
		JTcomposition.setText("");
		JTeffets.setText("");
		JTcontreIndic.setText("");
		JTcodeFamille.setText("");
		JTlibelleFamille.setText("");
	}
}
