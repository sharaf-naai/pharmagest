package pharmacie.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.Insets;

import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import pharmacie.ui.theme.Carte;
import pharmacie.ui.theme.Theme;
import pharmacie.util.RegleGestionException;

public final class OutilsEcran {
    private OutilsEcran() {
    }

    public static void afficherErreur(Component parent, Exception e) {
        if (e instanceof RegleGestionException) {
            JOptionPane.showMessageDialog(parent, e.getMessage(), "Règle de gestion", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(parent, e.getMessage(), "Erreur de base de données", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void signalerAucunResultat(Component parent, String texteRecherche, int nbResultats) {
        String texte = texteRecherche.trim();
        if (nbResultats == 0 && !texte.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "Aucun résultat pour « " + texte + " ».", "Recherche",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static JTable creerTable(DefaultTableModel modele) {
        JTable table = new JTable(modele);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        return table;
    }

    public static DefaultTableModel creerModele(String... colonnes) {
        return new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };
    }

    public static void ajouterChamp(JPanel formulaire, int ligne, String libelle, JComponent champ) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridy = ligne;
        c.gridx = 0;
        c.anchor = GridBagConstraints.WEST;
        formulaire.add(etiquette(libelle), c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        formulaire.add(champ, c);
    }

    public static JLabel etiquette(String texte) {
        JLabel l = new JLabel(texte);
        l.setFont(Theme.police(Font.BOLD, 12.5f));
        l.setForeground(Theme.TEXTE);
        return l;
    }

    public static JLabel titreCarte(String texte) {
        JLabel titre = new JLabel(texte);
        titre.setFont(Theme.police(Font.BOLD, 14f));
        titre.setForeground(Theme.TEXTE);
        return titre;
    }

    public static Carte carteFormulaire(String titre, JComponent formulaire, JComponent boutons) {
        JPanel contenu = new JPanel(new BorderLayout(0, 12));
        contenu.setOpaque(false);
        contenu.add(titreCarte(titre), BorderLayout.NORTH);
        contenu.add(formulaire, BorderLayout.CENTER);
        contenu.add(boutons, BorderLayout.SOUTH);
        Carte carte = new Carte(new BorderLayout());
        carte.add(contenu, BorderLayout.NORTH);
        return carte;
    }

    public static void styliserListe(JComboBox<?> liste) {
        liste.setFont(Theme.police(13f));
    }

    public static String texteOuNull(JTextField champ) {
        String t = champ.getText().trim();
        return t.isEmpty() ? null : t;
    }
}
