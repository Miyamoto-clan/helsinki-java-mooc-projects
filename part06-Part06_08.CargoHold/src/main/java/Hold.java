import java.util.ArrayList;

public class Hold {

    private final ArrayList<Suitcase> suitcases;
    private int maxWeight;

    public Hold(int maxWeight) {
        this.suitcases = new ArrayList<>();
        this.maxWeight = maxWeight;
    }

    public void addSuitcase(Suitcase suitcase) {
        if (suitcase.totalWeight() + this.totalWeight() <= this.maxWeight) {
            this.suitcases.add(suitcase);
        }
    }

    public int totalWeight() {
        int total = 0;
        for (Suitcase s : this.suitcases) {
            total += s.totalWeight();
        }
        return total;
    }

    public void printItems() {
        for (Suitcase s : this.suitcases) {
            s.printItems();
        }
    }
    @Override
    public String toString() {
        if (this.suitcases.size() == 0) {
            return "The cargo hold is empty.";
        }
        return this.suitcases.size() + " suitcases (" + this.totalWeight() + " kg)";
    }
}

