import java.util.*;
import javax.swing.*;


public class BlackjackMain {
    Random rand = new Random();
    int bet = 0;
    ArrayList<Integer> cards = new ArrayList<>(); //arraylist holds the cards to simulate the probabilities of a real deck
    String answer;
    Blackjack player=new Blackjack();
    Blackjack dealer=new Blackjack();
    int cardValue=0;
    int cardA;
    int cardB;

    public void initializeGame(){
    cards.clear();
    for (int suit = 0; suit < 4; suit++) {
        for (int card = 1; card <= 13; card++) {
        cards.add(card);
        }
    }
}

    public void runGame(){
        while (player.moneyLeft()<1000){
        bet=Integer.parseInt(this.askForInput("How much would you like to bet for this round?"));
            while (player.enoughMoney(bet)){
                this.firstDealing();
            }

        }
        // for (int x=0; x<2; x++){
        //     if (player.ace()){
        //         answer=this.askForInput("You have " + player.cardValue + " and one is an ace. Would you like to hit or stand?");
        //     }
        // }
    }

    public void waitABeat(int ms){
        try {
            Thread.sleep(ms); //milliseconds
        } catch(Exception e){
        
        }
    }

    public String askForInput(String q){
        String s = (String)JOptionPane.showInputDialog(
                    new JFrame(),
                    q,
                    "Input Dialog",
                    JOptionPane.PLAIN_MESSAGE
        );
        return s;
    }

    public int cardSize(){
        return cards.size();
    }

    public void firstDealing(){
        int x =rand.nextInt(52);
        player.dealACard(cards.get(x));
        cards.remove(x);
        x=rand.nextInt(this.cardSize());
        dealer.dealACard(x);
        cards.remove(x);
        x =rand.nextInt(52);
        player.dealACard(cards.get(x));
        cards.remove(x);
        x=rand.nextInt(this.cardSize());
        dealer.dealACard(x);
        cards.remove(x);
    }
}


