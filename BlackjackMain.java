import java.util.*;
import javax.swing.*;


public class BlackjackMain {
    ArrayList<Blackjack> players = new ArrayList<Blackjack>();
    int numPlayers=Integer.parseInt(this.askForInput("How many players would you like? (Up to 4 allowed, insert the desired digit below)"));
    public void initializeGame(){
    for (int x=0; x<numPlayers;x++){
        players.add(new Blackjack());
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

    public static void main(String[] args) {
        new BlackjackMain();    
    }

}


