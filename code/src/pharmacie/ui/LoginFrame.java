package pharmacie.ui;

import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import pharmacie.dao.UtilisateurDAO;
import pharmacie.model.Utilisateur;
import pharmacie.ui.theme.Theme;
import pharmacie.util.DAOException;
import pharmacie.util.RegleGestionException;
import pharmacie.util.Session;

public class LoginFrame extends JFrame {
    private final PanneauConnexion panneau = new PanneauConnexion();
    private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    public LoginFrame() {
        super("PharmaGest - Connexion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImages(Theme.imagesApplication());
        setContentPane(panneau);

        panneau.boutonConnexion.addActionListener(e -> seConnecter());
        getRootPane().setDefaultButton(panneau.boutonConnexion);

        setSize(new Dimension(920, 560));
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void seConnecter() {
        try {
            Utilisateur u = utilisateurDAO.authentifier(panneau.champLogin.getText(),
                    new String(panneau.champMotDePasse.getPassword()));
            Session.ouvrir(u);
            new MainFrame().setVisible(true);
            dispose();
        } catch (RegleGestionException e) {
            // RG04
            panneau.messageErreur.setText(e.getMessage());
            panneau.champMotDePasse.setText("");
            panneau.champMotDePasse.requestFocusInWindow();
        } catch (DAOException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Erreur de base de données", JOptionPane.ERROR_MESSAGE);
        }
    }
}
