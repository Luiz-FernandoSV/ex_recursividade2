package view;

import controller.RecursividadeController;

public class Principal{
    public static void main(String args[]){
        RecursividadeController rc = new RecursividadeController();

        int[] vetor = {5,9,12,4,8,10,7};
        int resultado = rc.Recursividade2(vetor, vetor.length, vetor.length - 1);
        System.out.println("Resultado: "+resultado);
    }
}