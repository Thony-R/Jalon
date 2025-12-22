package Jalon;
import java.util.Scanner;
import Jalon.Outils.*;
public class Problème2 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int solde = 3000;
        int user;
        boolean boucle = true;

        while (boucle) 
        {
            System.out.print("\nBonjour, vous avez "+solde+" euro dans votre compte, combien voulez-vous retire ?\n> ");
            ScannersTypes.INT(sc);
            user = sc.nextInt();
            if (user>solde+500) 
            {
                System.out.println("\nVous n'avez pas les fonds");
            }
            else if (user%10 !=0) 
            {
                System.out.println("\nVous pouvez que retirer qu'en base de 10, le minimum est 10 euro.");
            }
            else
            {
                solde-=user;
                if (solde<0) 
                {
                    System.out.print("\n"+user+" euro a été retiré de votre compte, vous êtes à déouvert de "+solde+" euro.\n");
                }
                else
                {
                    System.out.print("\n"+user+" euro a été retiré de votre compte, il vous reste "+solde+" euro.\n");
                }
            }

            System.out.print("\nSouhaitez-vous retirer à nouveau ?\n> ");
            ScannersTypes.BOOL(sc);
            boucle = sc.nextBoolean();
        }
        System.out.println("Merci de votre visite, bonne journée au revoir !");
        sc.close();
    }
}
