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
    BlackjackTable game = new BlackjackTable("Blackjack", "blackjacktable.jpeg", 350, 350);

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
        playingTheGame:
            while (player.enoughMoney(bet)){
                this.firstDealing();
                if (player.hasBlackjack()){
                    if (dealer.hasBlackjack()){
                        game.displayMessage("It is a push. Both you and the dealer have 21.");
                        break;
                    }
                }
                answer=this.askForInput("You have " + player.handValue() + " in your hand. Would you like to hit or stand?");
                while (answer.toLowerCase().equals("hit")){
                        int x = rand.nextInt(cardSize());
                        player.dealACard(cards.get(x));
                        game.displayMessage("You drew a " + cards.get(x) + ".");
                        cards.remove(x);
                        if(player.bust()){
                            game.displayMessage("You busted because you had " + player.handValue()+ ".");
                            player.money -= bet;
                            break playingTheGame;
                        }
                        answer=this.askForInput("You have " + player.handValue() + " in your hand. Would you like to hit or stand?");
                    }
                while (dealer.handValue()<17){
                    int x = rand.nextInt(cardSize());
                    dealer.dealACard(cards.get(x));
                    game.displayMessage("The dealer drew a " + cards.get(x) + ".");
                    cards.remove(x);
                    if(dealer.bust()){
                        game.displayMessage("The dealer busted because they had " + dealer.handValue()+ ".");
                        player.money += bet;
                        break playingTheGame;
                    }
                }
                if(21-dealer.handValue()>21-player.handValue()){
                    //player wins
                }
                if(21-dealer.handValue()<21-player.handValue()){
                    //dealer wins
                }
                if(21-dealer.handValue()==21-player.handValue()){
                    game.displayMessage("It is a push. Both you and the dealer have 21.");
                    break;
                }
                }
            }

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


