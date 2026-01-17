import java.util.Scanner;
import java.util.Random;

public class Fisch {
    private Scanner scan;
    private User user;
    private FishingRod rod;
    public String[] fish = {"Boot", "Scrap Metal", "Minnow", "Salmon", "Cod", "Tuna", "Bass", "Squid", "Octopus", "Great White Shark", "Whale Shark", "Blue Whale", "Giant Squid", "Kraken"};
    public boolean quit;
    Random random;

    public Fisch() {
        scan = new Scanner(System.in);
        user = new User();
        rod = new FishingRod();
        random = new Random();
    }

    public void game() throws InterruptedException {
        quit = false;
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
        if (input.equals("f")) {
            castRod();
        }
        if (input.equals("s")) {
            sellInventory();
        }
        if (input.equals("r")) {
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
        action();
    }

    private void sellInventory() throws InterruptedException {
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
        user.clearInventory();
        action();
    }

    private void shop() throws InterruptedException {
        String input = "";
        System.out.println("Welcome to the shop! You currently have a " + rod.getRodType() + "!");
        if (rod.getRodType().equals("Basic Rod")) {
            System.out.println("Here are all the fishing rods you can buy, in order from worst to best:");
            System.out.println("Steady Rod - $100. Press 1 to buy.");
            System.out.println("Reinforced Rod - $500. Press 2 to buy.");
            System.out.println("Lucky Rod - $1,000. Press 3 to buy.");
            System.out.println("Kraken Rod - $10,000. Press 4 to buy.");
            input = scan.nextLine();
            if (input.equals("1") && user.getMoney() >= 100) {
                user.boughtSomething(100);
                rod.setRodLevel(2);
            }
            if (input.equals("2") && user.getMoney() >= 500) {
                user.boughtSomething(500);
                rod.setRodLevel(3);
            }
            if (input.equals("3") && user.getMoney() >= 1000) {
                user.boughtSomething(1000);
                rod.setRodLevel(4);
            }
            if (input.equals("4") && user.getMoney() >= 10000) {
                user.boughtSomething(10000);
                rod.setRodLevel(5);
            }
        } else if (rod.getRodType().equals("Steady Rod")) {
            System.out.println("Here are the fishing rods you can buy, in order from worst to best:");
            System.out.println("Reinforced Rod - $500. Press 1 to buy.");
            System.out.println("Lucky Rod - $1,000. Press 2 to buy.");
            System.out.println("Kraken Rod - $10,000. Press 3 to buy.");
            input = scan.nextLine();
            if (input.equals("1") && user.getMoney() >= 500) {
                user.boughtSomething(500);
                rod.setRodLevel(3);
            }
            if (input.equals("2") && user.getMoney() >= 1000) {
                user.boughtSomething(1000);
                rod.setRodLevel(4);
            }
            if (input.equals("3") && user.getMoney() >= 10000) {
                user.boughtSomething(10000);
                rod.setRodLevel(5);
            }
        } else if (rod.getRodType().equals("Reinforced Rod")) {
            System.out.println("Here are the fishing rods you can buy, in order from worst to best:");
            System.out.println("Lucky Rod - $1,000. Press 1 to buy.");
            System.out.println("Kraken Rod - $10,000. Press 2 to buy.");
            input = scan.nextLine();
            if (input.equals("1") && user.getMoney() >= 1000) {
                user.boughtSomething(1000);
                rod.setRodLevel(4);
            }
            if (input.equals("2") && user.getMoney() >= 10000) {
                user.boughtSomething(10000);
                rod.setRodLevel(5);
            }
        } else if (rod.getRodType().equals("Lucky Rod")) {
            System.out.println("The only rod better than yours is that Kraken Rod. It costs... $10,000. If you happen to have that much money just lying around somewhere, press 1 to buy the... Kraken Rod.");
            input = scan.nextLine();
            if (input.equals("1") && user.getMoney() >= 10000) {
                user.boughtSomething(10000);
                rod.setRodLevel(5);
            }
        } else if (rod.getRodType().equals("Kraken Rod")) {
            System.out.println("You have the best rod in the game! Unless you wanna keep fishing for no reason, press Q then Enter to quit the game.");
            input = scan.nextLine();
            if (input.equals("q")) {
                quit = true;
            }
        }
        if (!input.equals("q")) {
            System.out.println("Thanks for shopping with us!");
            action();
        }
    }

    private String getFishName() {
        int randomIdx = 0;
        if (rod.getRodLevel() == 1) {
            randomIdx = random.nextInt(3);
        }
        if (rod.getRodLevel() == 2) {
            randomIdx = random.nextInt(6);
        }
        if (rod.getRodLevel() == 3) {
            randomIdx = random.nextInt(9);
        }
        if (rod.getRodLevel() == 4) {
            randomIdx = random.nextInt(10);
        }
        if (rod.getRodLevel() == 5) {
            randomIdx = random.nextInt(14);
        }
        return fish[randomIdx];
    }
}