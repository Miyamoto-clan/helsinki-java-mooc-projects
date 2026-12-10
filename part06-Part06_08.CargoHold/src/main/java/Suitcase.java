import java.util.ArrayList;

public class Suitcase {
    private final ArrayList<Item> items;
    private final int maxWeight;

    public Suitcase(int maxWeight) {
        this.maxWeight = maxWeight;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (item.getWeight() + this.totalWeight() <= this.maxWeight) {
            this.items.add(item);
        }
    }

    public int totalWeight() {
        int total = 0;
        for (Item item : this.items) {
            total += item.getWeight();
        }
        return total;
    }

    public Item heaviestItem() {
        if (this.items.isEmpty()) {
            return null;
        }
        Item heaviest = this.items.get(0);

        for (Item item : this.items) {
            if (item.getWeight() > heaviest.getWeight()) {
                heaviest = item;
            }
        }
        return heaviest;
    }

    public ArrayList<Item> getItems() {
        return this.items;
    }

    public void printItems() {
        for (Item item : this.items) {
            System.out.println(item);
        }
    }

    @Override
    public String toString() {
        if (this.items.size() == 0) {
            return "no items (" + this.totalWeight() + " kg)";
        } else if (this.items.size() == 1) {
            return "1 item (" + this.totalWeight() + " kg)";
        } else {
            return this.items.size() + " items (" + this.totalWeight() + " kg)";
        }
    }
}