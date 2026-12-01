package locationvoiture;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.io.*;
public class Reservation extends JFrame {

    // Informations du client
    JTextField txtNom, txtPrenom, txtTelephone;

    // Informations de la voiture
    JComboBox<String> cbCategorie;
    JComboBox<String> cbVoiture;
    JLabel lblPrix;

    // Durée
    JTextField txtDuree;

    // Options supplémentaires
    JCheckBox chAssurance, chGPS;
    JCheckBox chConducteur, chSiegeBebe;

    // Résultat du calcul
    JLabel lblSousTotal, lblReduction;
    JLabel lblMontantReduction, lblTotal;

    // Boutons
    JButton btnCalculer, btnConfirmer, btnRetour;

    // Liste temporaire des réservations
    static ArrayList<Object[]> reservations = new ArrayList<>();

    // Voitures disponibles
    class VoitureOption {

        String marque;
        double prix;

        VoitureOption(String marque, double prix) {
            this.marque = marque;
            this.prix = prix;
        }

        public String toString() {
            return marque;
        }
    }

    ArrayList<VoitureOption> voitures = new ArrayList<>();

    // Constructeur
    public Reservation() {

        setTitle("Nouvelle réservation");
        setSize(700, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(0, 2, 8, 8));

        // Informations du client
        add(new JLabel("INFORMATIONS DU CLIENT"));
        add(new JLabel(""));

        add(new JLabel("Nom :"));
        txtNom = new JTextField();
        add(txtNom);

        add(new JLabel("Prénom :"));
        txtPrenom = new JTextField();
        add(txtPrenom);

        add(new JLabel("Téléphone :"));
        txtTelephone = new JTextField();
        add(txtTelephone);

        // Catégorie
        add(new JLabel("CATÉGORIE DE VOITURE"));
        add(new JLabel(""));

        add(new JLabel("Catégorie :"));

        cbCategorie = new JComboBox<>();
        cbCategorie.addItem("Choisir une catégorie");
        cbCategorie.addItem("Économique");
        cbCategorie.addItem("Classique");
        cbCategorie.addItem("Luxe");
        add(cbCategorie);

        // Voiture
        add(new JLabel("Voiture disponible :"));

        cbVoiture = new JComboBox<>();
        add(cbVoiture);

        add(new JLabel("Prix par jour :"));

        lblPrix = new JLabel("0 DT");
        add(lblPrix);

        // Durée
        add(new JLabel("Durée (jours) :"));

        txtDuree = new JTextField();
        add(txtDuree);

        // Options supplémentaires
        add(new JLabel("OPTIONS SUPPLÉMENTAIRES"));
        add(new JLabel(""));

        chAssurance = new JCheckBox("Assurance (20 DT/jour)");
        add(chAssurance);

        chGPS = new JCheckBox("GPS (10 DT/jour)");
        add(chGPS);

        chConducteur = new JCheckBox(
            "Conducteur supplémentaire (15 DT/jour)"
        );
        add(chConducteur);

        chSiegeBebe = new JCheckBox("Siège bébé (8 DT/jour)");
        add(chSiegeBebe);

        // Résultat du calcul
        add(new JLabel("RÉSULTAT DU CALCUL"));
        add(new JLabel(""));

        add(new JLabel("Sous-total :"));
        lblSousTotal = new JLabel("0 DT");
        add(lblSousTotal);

        add(new JLabel("Réduction :"));
        lblReduction = new JLabel("0 %");
        add(lblReduction);

        add(new JLabel("Montant de réduction :"));
        lblMontantReduction = new JLabel("0 DT");
        add(lblMontantReduction);

        add(new JLabel("Montant total :"));
        lblTotal = new JLabel("0 DT");
        add(lblTotal);

        // Boutons
        btnCalculer = new JButton("Calculer");
        add(btnCalculer);

        btnConfirmer = new JButton("Confirmer");
        add(btnConfirmer);

        btnRetour = new JButton("Retour");
        add(btnRetour);

        // Actions
        cbCategorie.addActionListener(e -> actualiserVoitures());

        cbVoiture.addActionListener(e -> afficherPrix());

        btnCalculer.addActionListener(e -> calculer());

        btnConfirmer.addActionListener(e -> confirmer());

        btnRetour.addActionListener(e -> dispose());

        setVisible(true);
    }

    // Afficher les voitures selon la catégorie

void actualiserVoitures() {
	    cbVoiture.removeAllItems();
	    voitures.clear();

	    String categorie = (String) cbCategorie.getSelectedItem();

	    if (categorie == null || categorie.equals("Choisir une catégorie")) {
	        lblPrix.setText("0 DT");
	        return;
	    }

	    try (BufferedReader br = new BufferedReader(new FileReader("voitures.txt"))) {

	        String ligne;

	        while ((ligne = br.readLine()) != null) {

	            if (ligne.trim().isEmpty()) continue;

	            String[] donnees = ligne.split(";");

	            if (donnees.length != 5) continue;

	            try {
	                String marque = donnees[1].trim();
	                String categorieVoiture = donnees[2].trim();
	                double prix = Double.parseDouble(donnees[4].trim());

	                if (categorieVoiture.equalsIgnoreCase(categorie.trim())) {
	                    voitures.add(new VoitureOption(marque, prix));
	                    cbVoiture.addItem(marque);
	                }
	            } catch (NumberFormatException ex) {
	                System.err.println("Ligne ignorée (prix invalide) : " + ligne);
	            }
	        }

	    } catch (IOException e) {
	        JOptionPane.showMessageDialog(this,
	            "Erreur de lecture du fichier voitures.txt : " + e.getMessage());
	        return;
	    }

	    if (cbVoiture.getItemCount() == 0) {
	        lblPrix.setText("0 DT");
	        JOptionPane.showMessageDialog(this,
	            "Aucune voiture disponible dans cette catégorie.");
	    } else {
	        cbVoiture.setSelectedIndex(0);
	        afficherPrix();
	    }
	
}

    // Afficher le prix de la voiture
    void afficherPrix() {

        int index = cbVoiture.getSelectedIndex();

        if (index >= 0 && index < voitures.size()) {

            lblPrix.setText(voitures.get(index).prix + " DT");

        } else {

            lblPrix.setText("0 DT");
        }
    }
 // Constantes (à placer en haut de la classe)
    private static final double PRIX_ASSURANCE = 20;
    private static final double PRIX_GPS = 10;
    private static final double PRIX_CONDUCTEUR = 15;
    private static final double PRIX_SIEGE_BEBE = 8;

    // Taux de réduction selon la durée
    private double getTauxReduction(int duree) {
        if (duree <= 3) return 0;
        if (duree <= 7) return 5;
        if (duree <= 14) return 10;
        return 15;
    }

    boolean calculer() {
        // Effacer les anciens résultats
        lblSousTotal.setText("0 DT");
        lblReduction.setText("0 %");
        lblMontantReduction.setText("0 DT");
        lblTotal.setText("0 DT");

        // Informations du client
        if (txtNom.getText().trim().isEmpty()
                || txtPrenom.getText().trim().isEmpty()
                || txtTelephone.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir les informations du client.");
            return false;
        }

        if (!txtTelephone.getText().trim().matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this, "Le téléphone doit contenir 8 chiffres.");
            return false;
        }

        // Catégorie et voiture
        int index = cbVoiture.getSelectedIndex();

        if (cbCategorie.getSelectedIndex() == 0
                || index < 0 || index >= voitures.size()) {
            JOptionPane.showMessageDialog(this, "Veuillez choisir une catégorie et une voiture.");
            return false;
        }

        // Durée
        int duree;
        try {
            duree = Integer.parseInt(txtDuree.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Veuillez saisir une durée entière valide.");
            return false;
        }

        if (duree <= 0) {
            JOptionPane.showMessageDialog(this, "La durée doit être positive.");
            return false;
        }

        // Calculs
        double base = voitures.get(index).prix * duree;

        double optionsParJour = 0;
        if (chAssurance.isSelected())  optionsParJour += PRIX_ASSURANCE;
        if (chGPS.isSelected())        optionsParJour += PRIX_GPS;
        if (chConducteur.isSelected()) optionsParJour += PRIX_CONDUCTEUR;
        if (chSiegeBebe.isSelected())  optionsParJour += PRIX_SIEGE_BEBE;

        double sousTotal = base + optionsParJour * duree;
        double taux = getTauxReduction(duree);
        double montantReduction = sousTotal * taux / 100;
        double total = sousTotal - montantReduction;

        // Affichage
        lblSousTotal.setText(String.format("%.2f DT", sousTotal));
        lblReduction.setText(String.format("%.0f %%", taux));
        lblMontantReduction.setText(String.format("%.2f DT", montantReduction));
        lblTotal.setText(String.format("%.2f DT", total));

        return true;
    }

    static int obtenirProchainNumero() {

        int dernierNumero = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("reservations.txt"))) {

            String ligne;

            while ((ligne = br.readLine()) != null) {

                String[] donnees = ligne.split(";");

                if (donnees.length == 6) {
                    try {
                        int numero = Integer.parseInt(donnees[0].trim());
                        if (numero > dernierNumero) {
                            dernierNumero = numero;
                        }
                    } catch (NumberFormatException e) {
                        // ligne ignorée
                    }
                }
            }

        } catch (FileNotFoundException e) {
            // Le fichier n'existe pas encore
        } catch (IOException e) {
            System.out.println("Erreur de lecture des réservations.");
        }

        return dernierNumero + 1;
    }

    // Confirmer la réservation
    void confirmer() {

        if (calculer()) {

            // Récupérer le prochain numéro
            int numero = obtenirProchainNumero();

            Object[] reservation = {

                numero,
                txtNom.getText() + " " + txtPrenom.getText(),
                txtTelephone.getText(),
                cbVoiture.getSelectedItem(),
                txtDuree.getText(),
                lblTotal.getText()
            };

            try {

                // Enregistrement dans le fichier texte
                PrintWriter pw = new PrintWriter(
                    new FileWriter("reservations.txt", true)
                );

                pw.println(
                    numero + ";" +
                    txtNom.getText() + " " + txtPrenom.getText() + ";" +
                    txtTelephone.getText() + ";" +
                    cbVoiture.getSelectedItem() + ";" +
                    txtDuree.getText() + ";" +
                    lblTotal.getText()
                );

                pw.close();

                // Ajouter à la liste
                reservations.add(reservation);

                JOptionPane.showMessageDialog(
                    this,
                    "Réservation numéro " + numero +
                    " confirmée avec succès !"
                );

                dispose();

            } catch (IOException e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de l'enregistrement de la réservation."
                );
            }
        }
    }
}
