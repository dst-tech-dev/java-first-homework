package JAVA;


// Import nécessaire pour utiliser Scanner (lire au clavier)
import java.util.Scanner;

// Import nécessaire pour utiliser Arrays (méthodes utilitaires sur les tableaux)
import java.util.Arrays;


public class Tbleau {

	


	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // --- 1️⃣ Création du tableau ---
	        System.out.print("Entrez la taille du tableau : ");
	        int n = sc.nextInt();                  // Lire la taille du tableau
	        int[] tab = new int[n];                // Créer un tableau de n entiers

	        // Remplissage du tableau par l'utilisateur
	        System.out.println("Entrez les valeurs du tableau :");
	        for (int i = 0; i < n; i++) {
	            System.out.print("Valeur " + (i + 1) + " : ");
	            tab[i] = sc.nextInt();
	        }

	        // --- 2️⃣ Trouver la valeur la plus proche de k ---
	        System.out.print("\nEntrez la valeur k à comparer : ");
	        int k = sc.nextInt();

	        int proche = tab[0];                   // On commence par le premier élément
	        for (int i = 1; i < tab.length; i++) {
	            // Si la valeur actuelle est plus proche de k, on met à jour "proche"
	            if (Math.abs(tab[i] - k) < Math.abs(proche - k)) {
	                proche = tab[i];
	            }
	        }
	        System.out.println("La valeur la plus proche de " + k + " est : " + proche);

	        // --- 3️⃣ Trier le tableau par ordre croissant ---
	        Arrays.sort(tab);                      // Trie automatique
	        System.out.println("\nTableau trié en ordre croissant :");
	        for (int val : tab) {
	            System.out.print(val + " ");
	        }

	        // --- 4️⃣ Afficher les extrémités du tableau ---
	        System.out.println("\n\nPremier élément : " + tab[0]);                 // minimum
	        System.out.println("Dernier élément : " + tab[tab.length - 1]);       // maximum

	        // --- 5️⃣ Insérer une valeur v dans le tableau ---
	        System.out.print("\nEntrez une nouvelle valeur à insérer : ");
	        int v = sc.nextInt();

	        // Création d'un nouveau tableau plus grand de 1 case
	        int[] nouveauTab = new int[tab.length + 1];

	        // Copier les anciennes valeurs
	        for (int i = 0; i < tab.length; i++) {
	            nouveauTab[i] = tab[i];
	        }

	        // Ajouter la nouvelle valeur à la fin
	        nouveauTab[tab.length] = v;

	        // Re-trier le tableau pour garder l'ordre croissant
	        Arrays.sort(nouveauTab);

	        // Affichage du tableau après insertion
	        System.out.println("\nTableau après insertion et tri :");
	        for (int val : nouveauTab) {
	            System.out.print(val + " ");
	        }

	        sc.close(); // Fermer le scanner
	    }
	}
