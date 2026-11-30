import java.awt.Color;

public class Blackjack {
    int money=100;
    BlackjackTable deal;

    public Blackjack(){
        BlackjackTable deal = new BlackjackTable();
        deal.setBackground(Color.WHITE);
    }
    public String newDeal(){
        return "Would you like to hit or stand?";
    }

    public String lose(){
        deal.setBackground(Color.RED);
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

}