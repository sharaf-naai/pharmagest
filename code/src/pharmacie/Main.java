package pharmacie;

import javax.swing.SwingUtilities;

import pharmacie.ui.LoginFrame;
import pharmacie.ui.theme.Theme;

public class Main {
    public static void main(String[] args) {
        // on lance l'interface dans le thread de Swing
        SwingUtilities.invokeLater(() -> {
            Theme.installer();
            new LoginFrame().setVisible(true);
        });
    }
}
