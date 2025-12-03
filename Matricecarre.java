package JAVA;

import java.util.Scanner;

public class Matricecarre {

	public static void main(String[] args) {
		
		//creation de la matrice carre 
		
		int [][] matrice = {
				
				{1,2,3},   // ligne 0  (première ligne
				{4,5,6},    // ligne 1
				{7,8,9},     // ligne 2  dernière ligne  
				};
		
		//affichage gloabl de la matrice 
		System.out.println("matrice complet :");
		for (int i = 0 ; i < matrice.length; i++) { //  i parcourt toutes les lignes
			for (int j= 0; j < matrice[i].length; j++) {  // j parcourt toutes les colonnes
		     System.out.println(matrice[i][j] + " ");
		}
		  System.out.println(); // Retour a la ligne apres chaque ligne 
	}
	 
		Scanner sc = new Scanner(System.in);// la partie de saisi pour utilisateur 
		System.out.print("\n tape -1 (haut), -2 (bas), -3(gauche), -4(droit)");
		
		int choix = sc.nextInt();
		
		//affichage selon la demende 
		
		switch(choix) {
		
		case -1:
			//linge du haut
			 // matrice[0] = première ligne (index 0)
			System.out.println("\n ligne du haut ");       
			for (int j = 0; j < matrice[0].length; j++) {  // j va parcourir toutes les colonnes de la première ligne   matrice[0].length = nombre de colonnes
			 System.out.print(matrice[0][j] + " ");
		}
		
		break;
		
	 
	 case -2:
		// matrice.length = nombre total de lignes
       
         System.out.println("\nLigne du bas :");
         for (int j = 0; j < matrice[matrice.length - 1].length; j++) {  // matrice.length - 1 = index de la dernière ligne
             System.out.print(matrice[matrice.length - 1][j] + " ");
         }
         break;
         
	 case -3:
         // Colonne de gauche = colonne 0
         System.out.println("\nColonne de gauche :");
         for (int i = 0; i < matrice.length; i++) {
             System.out.print(matrice[i][0] + " "); // matrice[i][0] = valeur de la première colonne
         }
         break;
         

     case -4:
         // Colonne de droite = dernière colonne = matrice[i].length - 1
         System.out.println("\nColonne de droite :");
         for (int i = 0; i < matrice.length; i++) {
             System.out.print(matrice[i][matrice[i].length - 1] + " "); // matrice[i].length - 1 = dernière colonne
         }
         break;

     default:
         System.out.println("Choix invalide.");
 }
}
	}


