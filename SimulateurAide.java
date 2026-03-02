import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * Simulateur de Bureau d'Aide - Application simple pour gérer les tickets
 * Auteur: Mahad Mouhoumed
 * Numéro étudiant: 2708767
 * Collège La Cité
 */
public class SimulateurAide {
    
    private static ArrayList<Ticket> listeTickets = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int prochainId = 1;
    
    public static void main(String[] args) {
        boolean continuer = true;
        
        System.out.println("=== Simulateur de Bureau d'Aide ===");
        System.out.println("Bienvenue!");
        
        while (continuer) {
            afficherMenu();
            int choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la ligne
            
            switch (choix) {
                case 1:
                    creerTicket();
                    break;
                case 2:
                    afficherTousTickets();
                    break;
                case 3:
                    rechercherTicket();
                    break;
                case 4:
                    modifierStatut();
                    break;
                case 5:
                    supprimerTicket();
                    break;
                case 6:
                    afficherStatistiques();
                    break;
                case 7:
                    continuer = false;
                    System.out.println("Au revoir!");
                    break;
                default:
                    System.out.println("Choix invalide!");
            }
        }
    }
    
    private static void afficherMenu() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Créer un ticket");
        System.out.println("2. Afficher tous les tickets");
        System.out.println("3. Rechercher un ticket");
        System.out.println("4. Modifier le statut d'un ticket");
        System.out.println("5. Supprimer un ticket");
        System.out.println("6. Afficher les statistiques");
        System.out.println("7. Quitter");
        System.out.print("Votre choix: ");
    }
    
    private static void creerTicket() {
        System.out.println("\n--- Créer un Ticket ---");
        
        System.out.print("Nom du client: ");
        String nomClient = scanner.nextLine();
        
        System.out.print("Email du client: ");
        String emailClient = scanner.nextLine();
        
        System.out.print("Sujet du problème: ");
        String sujet = scanner.nextLine();
        
        System.out.print("Description: ");
        String description = scanner.nextLine();
        
        System.out.print("Priorité (Basse/Moyenne/Haute): ");
        String priorite = scanner.nextLine();
        
        Ticket ticket = new Ticket(prochainId, nomClient, emailClient, sujet, description, priorite);
        listeTickets.add(ticket);
        prochainId++;
        
        System.out.println("Ticket #" + ticket.getId() + " créé avec succès!");
    }
    
    private static void afficherTousTickets() {
        if (listeTickets.isEmpty()) {
            System.out.println("\nAucun ticket dans la liste.");
            return;
        }
        
        System.out.println("\n=== Liste des Tickets ===");
        for (Ticket t : listeTickets) {
            System.out.println(t);
            System.out.println("-".repeat(60));
        }
    }
    
    private static void rechercherTicket() {
        System.out.print("\nEntrez l'ID du ticket: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        for (Ticket t : listeTickets) {
            if (t.getId() == id) {
                System.out.println("\nTicket trouvé:");
                System.out.println(t);
                return;
            }
        }
        System.out.println("Ticket non trouvé.");
    }
    
    private static void modifierStatut() {
        System.out.print("\nEntrez l'ID du ticket: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        for (Ticket t : listeTickets) {
            if (t.getId() == id) {
                System.out.println("Statut actuel: " + t.getStatut());
                System.out.print("Nouveau statut (Ouvert/En cours/Résolu/Fermé): ");
                String nouveauStatut = scanner.nextLine();
                t.setStatut(nouveauStatut);
                System.out.println("Statut modifié avec succès!");
                return;
            }
        }
        System.out.println("Ticket non trouvé.");
    }
    
    private static void supprimerTicket() {
        System.out.print("\nEntrez l'ID du ticket: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        for (int i = 0; i < listeTickets.size(); i++) {
            if (listeTickets.get(i).getId() == id) {
                listeTickets.remove(i);
                System.out.println("Ticket supprimé avec succès!");
                return;
            }
        }
        System.out.println("Ticket non trouvé.");
    }
    
    private static void afficherStatistiques() {
        if (listeTickets.isEmpty()) {
            System.out.println("\nAucun ticket dans la liste.");
            return;
        }
        
        int total = listeTickets.size();
        int ouverts = 0;
        int enCours = 0;
        int resolus = 0;
        int fermes = 0;
        
        for (Ticket t : listeTickets) {
            String statut = t.getStatut();
            if (statut.equals("Ouvert")) ouverts++;
            else if (statut.equals("En cours")) enCours++;
            else if (statut.equals("Résolu")) resolus++;
            else if (statut.equals("Fermé")) fermes++;
        }
        
        System.out.println("\n=== Statistiques ===");
        System.out.println("Total de tickets: " + total);
        System.out.println("Ouverts: " + ouverts);
        System.out.println("En cours: " + enCours);
        System.out.println("Résolus: " + resolus);
        System.out.println("Fermés: " + fermes);
    }
}

/**
 * Classe représentant un ticket d'aide
 */
class Ticket {
    private int id;
    private String nomClient;
    private String emailClient;
    private String sujet;
    private String description;
    private String priorite;
    private String statut;
    private String dateCreation;
    
    public Ticket(int id, String nomClient, String emailClient, String sujet, 
                  String description, String priorite) {
        this.id = id;
        this.nomClient = nomClient;
        this.emailClient = emailClient;
        this.sujet = sujet;
        this.description = description;
        this.priorite = priorite;
        this.statut = "Ouvert";
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.dateCreation = sdf.format(new Date());
    }
    
    public int getId() {
        return id;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    @Override
    public String toString() {
        return "\nTicket #" + id +
               "\nClient: " + nomClient + " (" + emailClient + ")" +
               "\nSujet: " + sujet +
               "\nDescription: " + description +
               "\nPriorité: " + priorite +
               "\nStatut: " + statut +
               "\nDate de création: " + dateCreation;
    }
}
