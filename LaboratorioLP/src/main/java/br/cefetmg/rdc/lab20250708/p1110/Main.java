
package br.cefetmg.rdc.lab20250708.p1110;
import java.util.Scanner;

import br.cefetmg.rdc.lab20250617.DequeEncadeado;

class Deque {
    DequeEncadeado cards = new DequeEncadeado();
    int[] discartedCards;
    
    void sizeDiscartedCards (int size) {
        discartedCards = new int[size];
    } 
    
    void setDiscartedCards (int item, int i) {
        discartedCards[i] = item;
    }
    
    void loadCards (int size){
        for(int i = 0; i < size; i++){
            cards.inserirNoInicio(i + 1);
        }
    }
    
    Integer moveCards() {
        if (cards.tamanho() < 2) return null;
        
        int tempValue = cards.removerUltimo();
        int movedValue = cards.removerUltimo();
        
        cards.inserirNoInicio(movedValue);
        
        return tempValue;
    }
    
   
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        while(true) {
        
            int cardSize = input.nextInt();
            
            if (cardSize == 0) break;
        
            Deque deque = new Deque();
        
            deque.sizeDiscartedCards(cardSize);
        
            deque.loadCards(cardSize);
            
            while (deque.cards.tamanho() != 1) {
                
            }
        }
        
    }
}
