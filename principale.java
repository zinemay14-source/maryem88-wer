package locationvoiture;

import javax.swing.*;
import java.awt.*;

public class principale extends JFrame {

    private static final Color FOND = new Color(23, 37, 84);

    JButton btnReservation;
    JButton btnVoitures;
    JButton btnGestion;
    JButton btnQuitter;

    public principale() {

        Container C = getContentPane();
        C.setLayout(new BorderLayout());
        C.setBackground(FOND);

        btnReservation = creerBouton("Nouvelle réservation", new Color(37, 99, 235));
        btnVoitures    = creerBouton("Gestion des voitures", new Color(15, 118, 110));
        btnGestion     = creerBouton("Gestion des réservations", new Color(71, 85, 105));
        btnQuitter     = creerBouton("Quitter", new Color(185, 28, 28));

        // Titre
        JLabel titre = new JLabel("LOCATION DE VOITURES");
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("Arial", Font.BOLD, 25));
        titre.setHorizontalAlignment(SwingConstants.CENTER);

        // Sous-titre
        JLabel sousTitre = new JLabel("Bienvenue dans votre espace de gestion");
        sousTitre.setForeground(new Color(203, 213, 225));
        sousTitre.setFont(new Font("Arial", Font.PLAIN, 14));
        sousTitre.setHorizontalAlignment(SwingConstants.CENTER);

        // Panel du haut
        JPanel haut = new JPanel(new GridLayout(2, 1));
        haut.setBackground(FOND);
        haut.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        haut.add(titre);
        haut.add(sousTitre);

        // Panel des boutons
        JPanel centre = new JPanel(new GridLayout(4, 1, 10, 10));
        centre.setBackground(FOND);
        centre.setBorder(BorderFactory.createEmptyBorder(20, 100, 40, 100));
        centre.add(btnReservation);
        centre.add(btnVoitures);
        centre.add(btnGestion);
        centre.add(btnQuitter);
        C.add(haut, BorderLayout.NORTH);
        C.add(centre, BorderLayout.CENTER);

        // Actions
        btnReservation.addActionListener(e -> new Reservation().setVisible(true));
        btnVoitures.addActionListener(e -> new gestionVoitures().setVisible(true));
        btnGestion.addActionListener(e -> new gestionReservation().setVisible(true));
        btnQuitter.addActionListener(e -> System.exit(0));
    }

    // Méthode pour éviter de répéter le style 4 fois
    private JButton creerBouton(String texte, Color couleur) {
        JButton b = new JButton(texte);
        b.setBackground(couleur);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorderPainted(false);
        return b;
    }

    public static void main(String[] args) {

        principale f = new principale();
        f.setTitle("Service de location de voitures");
        f.setSize(600, 500);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}