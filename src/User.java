import java.util.ArrayList;

public class User {
    private ArrayList<String> inventory;
    private int money;

    public User() {
        inventory = new ArrayList<>();
        money = 0;
    }

    public int getMoney() {
        return money;
    }

    public void addMoney(int money) {
        this.money += money;
    }

    public ArrayList<String> getInventory() {
        return inventory;
    }

    public void addFishToInventory(String fish) {
        inventory.add(fish);
    }
}
