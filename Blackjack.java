import java.util.ArrayList;
import java.util.Random;

public class Blackjack {
    Random rand = new Random();
    int money=100;
    ArrayList<Integer> hand = new ArrayList<>();
    int cardValue=0;
    private BlackjackTable setUp;


    public Blackjack(BlackjackTable table) {
        setUp = table;
    }

    public String newDeal(){
        return "Would you like to hit or stand?";
    }

    public String insufficientMoney(){
        return "Sorry, you do not have enough honor that bet.";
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
        if (a==11||a==12||a==13){
            a=10;
        }
        hand.add(a);
        return a;
    }

    public int changeCardValue(int x){
        cardValue+=x;
        return cardValue;
    }
    public boolean ace(){
        return hand.contains(1);
        }

    public boolean hasBlackjack(){
        if (hand.contains(1)&&hand.contains(10)){
            return true;
        }
        return false;
    }

    public int handValue(){
        cardValue=0;
        int aces = 0;
        for (int card:hand){
            if (card==1){
                aces++;
                cardValue+=11;
            }
            else if (card>=10){
                cardValue+=10;
            }
            else{
                cardValue+=card;
            }
        }
        while (cardValue > 21 && aces > 0) {
            cardValue -= 10;
            aces--;
        }
        return cardValue;
    }

    public boolean bust(){
        return this.handValue()>21;
    }
    
    public void resetHand(){
        hand.clear();
        cardValue = 0;
    }
}