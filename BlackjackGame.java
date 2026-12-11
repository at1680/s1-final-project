import java.util.*;
import javax.swing.*;


public class BlackjackGame {
    
    Random rand = new Random();
    int bet = 0;
    ArrayList<Integer> cards = new ArrayList<>(); //arraylist holds the cards to simulate the probabilities of a real deck
    String answer;
    int cardValue=0;
    BlackjackTable game;
    int cardDrawn;
    int x=0;
    Blackjack player;
    Blackjack dealer;

    public BlackjackGame(){
        System.out.println(System.getProperty("user.dir"));
        game = new BlackjackTable("Blackjack", "table.jpg", 539, 360);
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
        money:
        while (player.moneyLeft()<10000){
            if (player.moneyLeft()==0){
                game.displayMessage("You cannot play anymore, you have no money!");
                game.changeBackground("lose.jpeg");
                this.waitABeat(2000);
                break money;
            }
            if (player.moneyLeft()>=1000){
                game.displayMessage("You cannot play anymore, you have too much money!");
                game.changeBackground("win.jpeg");
                this.waitABeat(2000);
                break money;
            }
            player.resetHand();
            dealer.resetHand();
            try {
                bet = Integer.parseInt(this.askForInput("How much would you like to bet for this round? You have " + player.moneyLeft() + " dollars left."));
            }
            catch (NumberFormatException e) {
                game.displayMessage("Please enter a valid number.");
                continue;
            }

            while (!player.enoughMoney(bet)){
                game.displayMessage("You don't have that much money");
                this.waitABeat(2000);
                try {
                    bet = Integer.parseInt(this.askForInput("How much would you like to bet for this round? You have " + player.moneyLeft() + " dollars left."));
                }
                catch (NumberFormatException e) {
                    game.displayMessage("Please enter a valid number.");
                    continue;
                }
            }
        
        playingTheGame:
            while (player.enoughMoney(bet)){
                this.firstDealing();
                if (player.hasBlackjack()){
                    if (dealer.hasBlackjack()){
                        game.displayMessage("It is a push. Both you and the dealer have 21.");
                        break playingTheGame;
                    }
                }

                answer=this.askForInput("You have " + player.handValue() + " in your hand. Would you like to hit or stand?");
                while (answer.toLowerCase().equals("hit")){
                        int x = rand.nextInt(cards.size());
                        cardDrawn=player.dealACard(cards.get(x));
                        game.changeBackground(cardDrawn+".jpeg");
                        game.displayMessage("You drew a " + cardDrawn + ".");
                        this.waitABeat(2000);
                        game.changeBackground("table.jpg");
                        cards.remove(x);
                        if(player.bust()){
                            game.displayMessage("You busted because you had " + player.handValue()+ ".");
                            game.changeBackground("lose.jpeg");
                            this.waitABeat(2000);                            
                            player.money -= bet;
                            break playingTheGame;
                        }
                        answer=this.askForInput("You have " + player.handValue() + " in your hand. Would you like to hit or stand?");
                        }


                game.displayMessage("The dealer has " + dealer.handValue() + ".");
                this.waitABeat(2000);
                while (dealer.handValue()<17){
                    x = rand.nextInt(cards.size());
                    cardDrawn=dealer.dealACard(cards.get(x));
                    game.displayMessage("The dealer drew a " + cardDrawn + ".");
                    game.changeBackground(cardDrawn+".jpeg");
                    cards.remove(x);
                    this.waitABeat(2000);
                    game.changeBackground("table.jpg");
                    game.displayMessage("The dealer has " + dealer.handValue() + ".");
                    if(dealer.bust()){
                        game.displayMessage("The dealer busted because they had " + dealer.handValue()+ ".");
                        game.changeBackground("win.jpeg");
                        this.waitABeat(2000);
                        player.money += bet;
                        break playingTheGame;
                    }
                }




                if(21-dealer.handValue()>21-player.handValue()){
                    game.displayMessage("You win. You had " + player.handValue() + " and the dealer had " + dealer.handValue() + ".");
                    game.changeBackground("win.jpeg");
                    this.waitABeat(2000);
                    player.money += bet;
                    break playingTheGame;
                }
                if(21-dealer.handValue()<21-player.handValue()){
                    game.displayMessage("You lose. You had " + player.handValue() + " and the dealer had " + dealer.handValue() + ".");
                    game.changeBackground("lose.jpeg");
                    this.waitABeat(2000);
                    player.money -= bet;
                    break playingTheGame;
                }
                if(dealer.handValue()==player.handValue()){
                    game.displayMessage("It is a push. Both you and the dealer have " + player.handValue() + ".");
                    this.waitABeat(2000);
                    break playingTheGame;
                }    
            }
                game.changeBackground("table.jpg");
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
        cardDrawn=player.dealACard(cards.get(x));
        game.displayMessage("Your card...");
        game.changeBackground(cardDrawn+".jpeg");
        this.waitABeat(3000);
        cards.remove(x);

        x =rand.nextInt(cards.size());
        cardDrawn=player.dealACard(cards.get(x));
        game.displayMessage("Your card...");
        game.changeBackground(cardDrawn+".jpeg");
        this.waitABeat(3000);
        cards.remove(x);

        x=rand.nextInt(cards.size());
        cardDrawn=dealer.dealACard(cards.get(x));
        game.displayMessage("Dealer's card...");
        game.changeBackground(cardDrawn+".jpeg");
        this.waitABeat(3000);
        cards.remove(x);

        x=rand.nextInt(cards.size());
        cardDrawn=dealer.dealACard(cards.get(x));
        game.displayMessage("Dealer's card...");
        game.changeBackground(cardDrawn+".jpeg");
        this.waitABeat(3000);
        cards.remove(x);

        game.changeBackground("table.jpg");
    }
    
}




