
package locationvoiture;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class gestionReservation extends JFrame {

    JTable tableau;
    DefaultTableModel modele;

    JButton btnActualiser;
    JButton btnRetour;

    public gestionReservation() {
        setTitle("Gestion des réservations");
        setSize(850, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Titre
        JLabel titre = new JLabel(
            "LISTE DES RÉSERVATIONS",
            JLabel.CENTER
        );

        titre.setFont(new Font("Arial", Font.BOLD, 20));
        add(titre, BorderLayout.NORTH);

        // Colonnes
        String[] colonnes = {
            "N° Réservation",
            "Nom du client",
            "Téléphone",
            "Voiture",
            "Durée (jours)",
            "Montant total"
        };

        modele = new DefaultTableModel(colonnes, 0) {

            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };

        tableau = new JTable(modele);

        JScrollPane scroll = new JScrollPane(tableau);
        add(scroll, BorderLayout.CENTER);

        // Boutons
        JPanel panneau = new JPanel();

        btnActualiser = new JButton("Actualiser");
        btnRetour = new JButton("Retour");

        panneau.add(btnActualiser);
        panneau.add(btnRetour);

        add(panneau, BorderLayout.SOUTH);

        // Actions
        btnActualiser.addActionListener(e -> actualiser());

        btnRetour.addActionListener(e -> dispose());

        actualiser();

        setVisible(true);
    }

    // Lire les réservations depuis le fichier
    void actualiser() {
        modele.setRowCount(0);
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("reservations.txt")
            );

            String ligne;

            while ((ligne = br.readLine()) != null) {

                String[] donnees = ligne.split(";");

                if (donnees.length == 6) {
                    modele.addRow(donnees);
                }
            }

            br.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                this, "Erreur : " + e.getMessage()
            );
        }
    }
    }

