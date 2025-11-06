import java.util.Scanner;
// 1. Système de Facturation Électrique

//public class Main {
//  public static void main(String[] args) {
//  Scanner scanner = new Scanner(System.in);
//      System.out.print("Entrer le nombre d'unités consommées : ");
//       int nombre = scanner.nextInt();
//      int montant = 0;
//      if (nombre <= 100) {
//          montant = nombre * 1;
//      } else if (nombre <= 300) {
//          montant = 100 * 1 + (nombre - 100) * 1;
//      } else {
//          montant = 100 * 1 + 200 * 1 + (nombre - 300) * 2;
//      }
//      int taxe = (int)(montant * 0.10);
//      int total = montant + taxe;
//
//      System.out.println("Facture avant taxe : " + montant + " MAD");
//      System.out.println("Taxe (10%) : " + taxe + " MAD");
//      System.out.println("Facture totale : " + total + " MAD");}}
// 2. Robot Navigateur
//public class Main {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int x = 0;
//        int y = 0;
//        System.out.print("Combien de commandes voulez-vous entrer  ");
//        int n = scanner.nextInt();
//        scanner.nextLine();
//        for (int i = 1; i <= n; i++) {
//            System.out.print("Entrez la commande " + i );
//            String comande = scanner.nextLine().trim().toUpperCase();
//
//            switch(comande) {
//                case "UP":
//                    y += 1;
//                    break;
//                case "DOWN":
//                    y -= 1;
//                    break;
//                case "LEFT":
//                    x -= 1;
//                    break;
//                case "RIGHT":
//                    x += 1;
//                    break;
//                default:
//                    System.out.println("Commande inconnue : " + comande);}
//            System.out.println("Position actuelle : (" + x + ", " + y + ")");
//        }
//        System.out.println("Position finale : (" + x + ", " + y + ")");
//        if (x == 0 && y == 0) {
//            System.out.println("Le robot est revenu au point de départ.");
//        } else {
//            System.out.println("Le robot n'est pas revenu au point de départ.");
//        }}}
//3 . Plan de Répartition dans une Salle de Classe
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le nombre d'étudiants  : ");
        int N = scanner.nextInt();
        System.out.print("Entrez le nombre de bancs  : ");
        int n = scanner.nextInt();
        int capacité = 2;
        int etudiant = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print("Banc " + i + " : ");
            int count = 0;
 while (count < capacité && etudiant <= N) {
            System.out.print("Étudiant " + etudiant);
 etudiant++;
 count++;
     if (count < capacité && etudiant <= N) {
         System.out.print(", ");
     }}
 System.out.println();}
     if (etudiant <= N) {
            for (int reste = etudiant; reste <= N; reste++) {
                System.out.println("Étudiant " + reste + " ne trouve pas de place");}}}}
