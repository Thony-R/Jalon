package Jalon;
import java.util.Scanner;
import Jalon.Outils.*;

public class Problème1 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        boolean a,b,c;

        System.out.println("Nous calculon l'expression booléenne : A ou B et non(c) est vrai ou faux");

        System.out.print("\nValeur de A :(true / false)\n> ");
        ScannersTypes.BOOL(sc);
        a = sc.nextBoolean();
        System.out.print("\nValeur de B :(true / false)\n> ");
        ScannersTypes.BOOL(sc);
        b = sc.nextBoolean();
        System.out.print("\nValeur de C :(true / false)\n> ");
        ScannersTypes.BOOL(sc);
        c = sc.nextBoolean();
        sc.close();

        if (a || b && !c) 
        {
            System.out.print("l'expression booléenne est vrai.");
        }
        else
        {
            System.out.print("l'expression booléenne est faux.");
        }
    }
}
