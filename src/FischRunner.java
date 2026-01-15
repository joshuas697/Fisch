import java.util.ArrayList;

public class FischRunner {
    public static void main(String[] args) throws InterruptedException {
        Fisch game = new Fisch();
        game.game();


        ArrayList<Coin> coins = new ArrayList<>();
        coins.add(new Coin("quarter", 25));
        coins.add(new Coin("dime", 10));

        for (Coin coin : coins) {
            if (coin.getName().equals("quarter")) {
                System.out.println("quarter worth " + coin.getValue());
            }
        }
    }
}
