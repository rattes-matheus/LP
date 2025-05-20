package br.cefetmg.rdc.Lista02.p1134;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        int somaAlcool, somaGasolina, somaDiesel;
        somaAlcool = somaGasolina = somaDiesel = 0;

        while (num != 4){
            switch (num){
                case 1:
                    somaAlcool++;
                    break;
                case 2:
                    somaGasolina++;
                    break;
                case 3:
                    somaDiesel++;
                    break;
            }
            num = in.nextInt();
        }

        System.out.printf("MUITO OBRIGADO\nAlcool: %d\nGasolina: %d\nDiesel: %d\n", somaAlcool, somaGasolina, somaDiesel);
    }
}
