package controller;

public class RecursividadeController {
    public RecursividadeController(){
        super();
    }

    /* 
        2. Criar uma aplicação em Java que tenha uma função recursiva que, recebendo um vetor de inteiros, o
        tamanho do vetor e o valor da última posição do vetor como o primeiro menor valor, retorne o menor
        valor contido neste vetor.
        O Código deve apresentar, em formato de comentário, como foi definida a condição de parada;
        O Código deve apresentar, em formato de comentário, como foi definida a relação de chamada dos passos;
    */

    public int Recursividade2(int[] vetor, int tamanho,int ultimaPosicao){
        if(tamanho == 0){
            return vetor[ultimaPosicao];
            // se o tamanho do vetor chegar a 0, retorna a ultima posição, no caso o menor encontrado
        }
        if(vetor[tamanho - 1] < vetor[ultimaPosicao]){
            ultimaPosicao = tamanho - 1; 
            // caso ache um valor menor que o da ultima posição, sobrescreve ele
        }
        return Recursividade2(vetor, tamanho - 1, ultimaPosicao); 
        // chamada recursiva, envia o vetor, o tamanho - 1, e a ultima posição / menor valor encontrado até o momento

        /* ex: {5,9,12,4,8,10,7};
           tamanho: 7
           ultima posição: 6 => 7

           10[5] < 7[6] => false;
           8[4] < 7[6] => false;
           4[3] < 7[6] = true, ultimaPosicao = 4
           12[2] <[3] 4 => false;
           9[1] < 4[3] => false;
           5[0] < 4[3] => false;
        */
    }
}
