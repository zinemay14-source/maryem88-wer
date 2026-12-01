package locationvoiture;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
public class gestionVoitures extends JFrame {
    private JTable table;
    private DefaultTableModel modele;
    public gestionVoitures() {

        setTitle("Gestion des voitures");
        setSize(750, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Création du tableau
        modele = new DefaultTableModel(
            new String[]{"Matricule", "Marque", "Catégorie",
                         "Nombre de places", "Prix par jour"}, 0
        );

        table = new JTable(modele);
        JScrollPane scroll = new JScrollPane(table);

        // Boutons
        JButton btnAjouter = new JButton("Ajouter");
        JButton btnModifier = new JButton("Modifier");
        JButton btnSupprimer = new JButton("Supprimer");
        JButton btnRetour = new JButton("Retour");

        JPanel panneau = new JPanel();

        panneau.add(btnAjouter);
        panneau.add(btnModifier);
        panneau.add(btnSupprimer);
        panneau.add(btnRetour);

        add(scroll, BorderLayout.CENTER);
        add(panneau, BorderLayout.SOUTH);

        // Charger les voitures depuis le fichier
        chargerVoitures();
        // Actions des boutons
        btnAjouter.addActionListener(e -> ajouterVoiture());
        btnModifier.addActionListener(e -> modifierVoiture());
        btnSupprimer.addActionListener(e -> supprimerVoiture());
        btnRetour.addActionListener(e -> dispose());
    }

    // Charger les voitures
    private void chargerVoitures() {
        modele.setRowCount(0);
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("voitures.txt")
            );
            String ligne;
            while ((ligne = br.readLine()) != null) {
                String[] donnees = ligne.split(";");
                if (donnees.length == 5) {
                    modele.addRow(new Object[]{
                        donnees[0],
                        donnees[1],
                        donnees[2],
                        Integer.parseInt(donnees[3]),
                        Double.parseDouble(donnees[4])
                    });
                }
            }

            br.close();

        } catch (FileNotFoundException e) {
            // Le fichier sera créé lors du premier enregistrement

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this, "Erreur lors du chargement des voitures."
            );
        }
    }

    // Enregistrer les voitures dans le fichier
    private void sauvegarderVoitures() {
        try {
            PrintWriter pw = new PrintWriter(
                new FileWriter("voitures.txt")
            );
            for (int i = 0; i < modele.getRowCount(); i++) {
                pw.println(
                    modele.getValueAt(i, 0) + ";" +
                    modele.getValueAt(i, 1) + ";" +
                    modele.getValueAt(i, 2) + ";" +
                    modele.getValueAt(i, 3) + ";" +
                    modele.getValueAt(i, 4)
                );
            }
            pw.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                this, "Erreur lors de l'enregistrement."
            );
        }
    }

    // Ajouter une voiture
    private void ajouterVoiture() {

        JTextField matricule = new JTextField();
        JTextField marque = new JTextField();

        String[] categories = {
            "Économique", "Classique", "Luxe"
        };

        JComboBox<String> categorie =
            new JComboBox<>(categories);

        JTextField places = new JTextField();
        JTextField prix = new JTextField();

        Object[] champs = {
            "Matricule :", matricule,
            "Marque :", marque,
            "Catégorie :", categorie,
            "Nombre de places :", places,
            "Prix par jour :", prix
        };

        int choix = JOptionPane.showConfirmDialog(
            this, champs, "Ajouter une voiture",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (choix == JOptionPane.OK_OPTION) {

            try {
                String m = matricule.getText().trim();
                String ma = marque.getText().trim();
                int p = Integer.parseInt(places.getText());
                double pr = Double.parseDouble(prix.getText());

                if (m.isEmpty() || ma.isEmpty() || p <= 0 || pr <= 0) {
                    JOptionPane.showMessageDialog(
                        this, "Veuillez remplir correctement les champs."
                    );
                    return;
                }

                for (int i = 0; i < modele.getRowCount(); i++) {
                    if (modele.getValueAt(i, 0).toString().equalsIgnoreCase(m)) {
                        JOptionPane.showMessageDialog(
                            this, "Cette matricule existe déjà."
                        );
                        return;
                    }
                }

                modele.addRow(new Object[]{
                    m, ma, categorie.getSelectedItem(), p, pr
                });

                sauvegarderVoitures();

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    this, "Le nombre de places et le prix doivent être numériques."
                );
            }
        }
    }

    // Modifier une voiture
    private void modifierVoiture() {
        int ligne = table.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(
                this, "Sélectionnez une voiture."
            );
            return;
        }

        JTextField matricule = new JTextField(
            modele.getValueAt(ligne, 0).toString()
        );

        JTextField marque = new JTextField(
            modele.getValueAt(ligne, 1).toString()
        );

        String[] categories = {
            "Économique", "Classique", "Luxe"
        };

        JComboBox<String> categorie =
            new JComboBox<>(categories);

        categorie.setSelectedItem(
            modele.getValueAt(ligne, 2).toString()
        );

        JTextField places = new JTextField(
            modele.getValueAt(ligne, 3).toString()
        );

        JTextField prix = new JTextField(
            modele.getValueAt(ligne, 4).toString()
        );

        Object[] champs = {
            "Matricule :", matricule,
            "Marque :", marque,
            "Catégorie :", categorie,
            "Nombre de places :", places,
            "Prix par jour :", prix
        };

        int choix = JOptionPane.showConfirmDialog(
            this, champs, "Modifier une voiture",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (choix == JOptionPane.OK_OPTION) {

            try {
                String m = matricule.getText().trim();
                String ma = marque.getText().trim();
                int p = Integer.parseInt(places.getText());
                double pr = Double.parseDouble(prix.getText());

                if (m.isEmpty() || ma.isEmpty() || p <= 0 || pr <= 0) {
                    JOptionPane.showMessageDialog(
                        this, "Veuillez remplir correctement les champs."
                    );
                    return;
                }

                for (int i = 0; i < modele.getRowCount(); i++) {
                    if (i != ligne &&
                        modele.getValueAt(i, 0).toString().equalsIgnoreCase(m)) {

                        JOptionPane.showMessageDialog(
                            this, "Cette matricule existe déjà."
                        );
                        return;
                    }
                }

                modele.setValueAt(m, ligne, 0);
                modele.setValueAt(ma, ligne, 1);
                modele.setValueAt(categorie.getSelectedItem(), ligne, 2);
                modele.setValueAt(p, ligne, 3);
                modele.setValueAt(pr, ligne, 4);

                sauvegarderVoitures();

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(
                    this, "Vérifiez les nombres saisis."
                );
            }
        }
    }

    // Supprimer une voiture
    private void supprimerVoiture() {
        int ligne = table.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(
                this, "Sélectionnez une voiture."
            );
            return;
        }
        int choix = JOptionPane.showConfirmDialog(
            this,
            "Voulez-vous vraiment supprimer cette voiture ?",
            "Confirmation",
            JOptionPane.YES_NO_OPTION
        );
        if (choix == JOptionPane.YES_OPTION) {
            modele.removeRow(ligne);
            sauvegarderVoitures();
        }
    }
}
