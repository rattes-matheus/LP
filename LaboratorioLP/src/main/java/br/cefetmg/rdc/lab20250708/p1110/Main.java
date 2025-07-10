
package br.cefetmg.rdc.lab20250708.p1110;
import java.util.Scanner;

import br.cefetmg.rdc.lab20250617.DequeEncadeado;

class Deque {
    private DequeEncadeado cards = new DequeEncadeado();
    private int[] discardedCards;
    
    public void initializeDiscardedCards (int size) {
        discardedCards = new int[size];
    } 
    
    public void setDiscardedCards (int item, int i) {
        discardedCards[i] = item;
    }
    
    public void loadCards (int size){
        for(int i = 0; i < size; i++){
            cards.inserirNoInicio(i + 1);
        }
    }
    
    public Integer removeCards() {
        if (cards.tamanho() < 2) return null;

        return cards.removerUltimo();
    }
    public Integer moveCards() {
        if (cards.tamanho() < 2) return null;

        int movedValue = cards.removerUltimo();
        cards.inserirNoInicio(movedValue);

        return movedValue;
    }

    public int getSize (){
        return cards.tamanho();
    }

    public int getRemainingCard(){
        return cards.removerUltimo();
    }

    public int[] getDiscardedCards(){
        return discardedCards;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        while(true) {
            int cardSize = input.nextInt();
            if (cardSize == 0) break;
        
            Deque deque = new Deque();
            deque.initializeDiscardedCards(cardSize - 1);
            deque.loadCards(cardSize);

            int aux = 0;
            while (deque.getSize() != 1) {
                Integer discarded = deque.removeCards();
                deque.moveCards();

                if (discarded != null) {
                    deque.setDiscardedCards(discarded, aux);
                    aux++;
                }
            }

            System.out.print("Discarded cards: ");
            for (int i = 0; i < aux; i++) {
                System.out.print(deque.getDiscardedCards()[i]);
                if (i < aux -1) System.out.print(", ");
            }
            System.out.println();


            System.out.printf("Remaining card: %d\n", deque.getRemainingCard());
        }
    }
}
