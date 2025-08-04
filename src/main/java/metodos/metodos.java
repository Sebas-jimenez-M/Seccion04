package metodos;

import java.util.Random;
import java.util.Scanner;

public class metodos {

    Scanner sc = new Scanner(System.in);

    public void grados() {
        System.out.print("Ingresa la temperatura: ");
        double f = sc.nextDouble();
        double celcius = (5 / 9) * (f - 32);
        System.out.println(f + " a celcius es = " + celcius);
    }

    public void hipotenusa() {
        System.out.print("Ingresa el lado 1: ");
        double la1 = sc.nextDouble();

        System.out.print("Ingresa el lado 2: ");
        double la2 = sc.nextDouble();

        double hipotenusa = Math.sqrt(Math.pow(la1, 2) + Math.pow(la2, 2));

        System.out.println("La hipotenusa = " + hipotenusa);
    }

    public void dados() {
        Random ra = new Random();
        int dado1 =ra.nextInt(6);
        int dado2 =ra.nextInt(6);
        
        System.out.println("Resultado de dado 1 = "+dado1);
        System.out.println("Resultado de dado 2 = "+dado2);
        
    }
}

