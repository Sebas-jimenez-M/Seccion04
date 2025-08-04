package seccion04;

import java.util.Scanner;
import metodos.metodos;

public class ej1 {

    public static void main(String[] args) {
        metodos me = new metodos();
        Scanner sc = new Scanner(System.in);

        System.out.print("que desea hacer temperatura = 1 , hipotenusa = 2 , dados = 3: ");
        int re = sc.nextInt();

        switch (re) {
            case 1:
                me.grados();
                break;
            case 2:
                me.hipotenusa();
                break;
            case 3:
                me.dados();
                break;

        }
    }

}
