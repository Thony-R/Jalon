package Jalon;
import java.util.Scanner;

import Jalon.Outils.ScannersTypes;

public class Problème3 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int nbUser;
        double calcul;

        System.out.print("\nCombien de fois voulez-vous compter en puissance de 2 ?\n> ");
        ScannersTypes.INT(sc);
        nbUser = sc.nextInt();

        for(int i =0;i <= nbUser;i++)
        {
            calcul = Math.pow(2, i);
            System.out.println("2 puissance "+ i+" = "+calcul);
        }
        sc.close();
    }
}
