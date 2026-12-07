import java.util.*;
import javax.swing.*;


public class BlackjackGame {
    Random rand = new Random();
    int bet = 0;
    ArrayList<Integer> cards = new ArrayList<>(); //arraylist holds the cards to simulate the probabilities of a real deck
    String answer;
    int cardValue=0;
    BlackjackTable game;
    Blackjack player;
    Blackjack dealer;

    public BlackjackGame(){
        game = new BlackjackTable("Blackjack", "blackjacktable.jpeg", 350, 350);
        player=new Blackjack(game);
        dealer=new Blackjack(game);
        initializeGame();
    }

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
        player.resetHand();
        dealer.resetHand();
        bet=Integer.parseInt(this.askForInput("How much would you like to bet for this round? You have " + player.moneyLeft() + " dollars left."));
        playingTheGame:
            while (player.enoughMoney(bet)){
                this.firstDealing();
                if (player.hasBlackjack()){
                    if (dealer.hasBlackjack()){
                        game.displayMessage("It is a push. Both you and the dealer have 21.");
                        break;
                    }
                }


                if (player.ace()){
                    player.changeCardValue(10);
                    answer=this.askForInput("You have " + player.handValue() + " in your hand and one is an ace. Would you like to hit or stand?");
                    while (answer.toLowerCase().equals("hit")){
                        int x = rand.nextInt(cards.size());
                        player.dealACard(cards.get(x));
                        game.displayMessage("You drew a " + cards.get(x) + ".");
                        cards.remove(x);
                        if(player.bust()){
                            player.changeCardValue(-10);
                        }
                        answer=this.askForInput("You have " + player.handValue() + " in your hand. Would you like to hit or stand?");
                    }
                }


                else{
                answer=this.askForInput("You have " + player.handValue() + " in your hand. Would you like to hit or stand?");
                while (answer.toLowerCase().equals("hit")){
                        int x = rand.nextInt(cards.size());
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
                }


                while (dealer.handValue()<17){
                    int x = rand.nextInt(cards.size());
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
                    game.displayMessage("You win. You had " + player.handValue() + " and the dealer had " + dealer.handValue() + ".");
                    game.changeBackground("images/win.jpeg");
                    player.money += bet;
                    break playingTheGame;
                }
                if(21-dealer.handValue()<21-player.handValue()){
                    game.displayMessage("You lose. You had " + player.handValue() + " and the dealer had " + dealer.handValue() + ".");
                    game.changeBackground("images/lose.webp");
                    player.money -= bet;
                    break playingTheGame;
                }
                if(dealer.handValue()==player.handValue()){
                    game.displayMessage("It is a push. Both you and the dealer have " + player.handValue() + ".");
                    break playingTheGame;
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


    public void firstDealing(){
        int x =rand.nextInt(cards.size());
        player.dealACard(cards.get(x));
        cards.remove(x);

        x=rand.nextInt(cards.size());
        dealer.dealACard(x);
        cards.remove(x);

        x =rand.nextInt(cards.size());
        player.dealACard(cards.get(x));
        cards.remove(x);

        x=rand.nextInt(cards.size());
        dealer.dealACard(x);
        cards.remove(x);
    }
    
}




