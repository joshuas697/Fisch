import java.util.ArrayList;
import java.util.Scanner;

public class Fisch {
    private Scanner scan;
    private User user;
    private FishingRod rod;
    public String[] fish = {"Boot", "Scrap Metal", "Minnow", "Salmon", "Cod", "Tuna", "Bass", "Squid", "Octopus", "Great White Shark", "Whale Shark", "Blue Whale", "Giant Squid", "Kraken"};

    public Fisch() {
        scan = new Scanner(System.in);
        user = new User();
        rod = new FishingRod();
    }

    public void game() throws InterruptedException {
        boolean quit = false;
        while (!quit) {
            String entered = action();
            if (entered.equals("q")) {
                quit = true;
            }
        }
    }

    private String action() throws InterruptedException {
        System.out.println("You have $" + user.getMoney());
        System.out.println("Press F to fish. Press S to sell your entire inventory. Press Press R to shop for fishing rods. Press Q to quit the game. After any input, make sure to press Enter.");
        String input = scan.nextLine();
        if (input.equals("F")) {
            castRod();
        }
        if (input.equals("S")) {
            sellInventory();
        }
        if (input.equals("R")) {
            shop();
        }
        return input;
    }

    private void castRod() throws InterruptedException {
        System.out.println("Fishing...");
        if (rod.getRodLevel() == 1) {
            Thread.sleep(3000);        }
        if (rod.getRodLevel() == 2) {
            Thread.sleep(2500);        }
        if (rod.getRodLevel() == 3) {
            Thread.sleep(2000);        }
        if (rod.getRodLevel() == 4) {
            Thread.sleep(1500);        }
        if (rod.getRodLevel() == 5) {
            Thread.sleep(1000);        }
        String caughtFish = getFishName();
        System.out.println("You caught a " + caughtFish + "!");
        user.addFishToInventory(caughtFish);
    }

    private void sellInventory() {
        for (int i = 0; i < user.getInventory().size(); i++) {
            if (user.getInventory().get(i).equals("Boot") || user.getInventory().get(i).equals("Scrap Metal")) {
                user.addMoney(50);
            }
            if (user.getInventory().get(i).equals("Minnow")) {
                user.addMoney(100);
            }
            if (user.getInventory().get(i).equals("Salmon") || user.getInventory().get(i).equals("Cod") || user.getInventory().get(i).equals("Tuna")) {
                user.addMoney(250);
            }
            if (user.getInventory().get(i).equals("Bass") || user.getInventory().get(i).equals("Squid")) {
                user.addMoney(500);
            }
            if (user.getInventory().get(i).equals("Octopus")) {
                user.addMoney(1000);
            }
            if (user.getInventory().get(i).equals("Great White Shark")) {
                user.addMoney(5000);
            }
            if (user.getInventory().get(i).equals("Whale Shark") || user.getInventory().get(i).equals("Blue Whale") || user.getInventory().get(i).equals("Giant Squid")) {
                user.addMoney(10000);
            }
            if (user.getInventory().get(i).equals("Kraken")) {
                user.addMoney(100000);
            }
        }
        user.getInventory().clear();
    }

    private void shop() {
        System.out.print("Welcome to the shop! You currently have a ");
        System.out.println("Here are the fishing rods we have for sale, in order from worst to best:");
        System.out.println("Wooden R");
    }

    private String getFishName() {
        int randomIdx = 0;
        if (rod.getRodLevel() == 1) {
            randomIdx = (int) (Math.random() * fish.length);
        }
        if (rod.getRodLevel() == 2) {
            randomIdx = (int) (Math.random() * fish.length);
        }
        if (rod.getRodLevel() == 3) {
            randomIdx = (int) (Math.random() * fish.length);
        }
        if (rod.getRodLevel() == 4) {
            randomIdx = (int) (Math.random() * fish.length);
        }
        if (rod.getRodLevel() == 5) {
            randomIdx = (int) (Math.random() * fish.length);
        }
        return fish[randomIdx];
    }


}
