import java.awt.Color;
import java.util.ArrayList;
import java.util.Random;

public class Blackjack {
    Random rand = new Random();
    int money=100;
    BlackjackTable deal; //arraylist holds the cards to simulate the probabilities of a real deck
    create an arraylist for the cards in the players hand
    int cardValue=0;
    int cardA=rand.nextInt(13)+1;
    int cardB=rand.nextInt(13)+1;

    public Blackjack(){
    }
    public String newDeal(){
        return "Would you like to hit or stand?";
    }

    public String lose(){
        return "Sorry, you have no money left. You lose.";
    }

    public String insufficientMoney(){
        return "Sorry, you do not have enough honor that bet.";
    }

    public String win(){
        deal.setBackground(Color.GREEN);
        return "You have won too much. You can cash out and leave.";
    }

    public int moneyLeft(){
        return money;
    }

    public boolean continuePlaying(){
        if (money==0)
            return false;
        else
            return true;
    }

    public boolean enoughMoney(int bet){
        if (money-bet<0){
            return false;
        }
        else
            return true;
    }

    public int dealACard(int a){
        cardA=a;
        if (cardA==11||cardA==12||cardA==13){
            cardA=10;
        }
        cardValue+=cardA;
        return cardA;
    }

    // public int dealSecondCard(int b){
    //     cardB=b;
    //     if (cardB==11||cardB==12||cardB==13){
    //         cardB=10;
    //     }
    //     cardValue=cardA+cardB;
    //     return cardValue;
    // }

    public boolean ace(){
        if (cardA==1){
            return true;
        }
        else if (cardB==1){
            return true;
        }
        return false;
    }

    public boolean hasBlackjack(){
        if ((cardA==1||cardB==1)||(cardB==10||cardA==10)){
            return true;
        }
        return false;
    }

    public int handValue(){
        return cardValue;
    }

    public boolean bust(){
        if (cardValue>21)
            return true;
        return false;
    }
    

}