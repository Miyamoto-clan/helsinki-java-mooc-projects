
import java.util.ArrayList;

public class SimpleCollection {

    private final String name;
    private final ArrayList<String> elements;

    public SimpleCollection(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public void add(String element) {

        this.elements.add(element);
    }

    public ArrayList<String> getElements() {
        return this.elements;
    }
    @Override
    public String toString() {
        if (this.elements.isEmpty()) {
            return "The collection " + this.name + " is empty.";
        }
        String suffix = this.elements.size() > 1 ? "s" : "";
        String result = "The collection " + this.name + " has " + this.elements.size() + " element" + suffix + ":\n"
                + String.join("\n", this.elements);
        return result;
    }

    /*
    @Override
    public String toString() {
        if (elements.isEmpty()) {
            return "The collection " + this.name + " is empty.";
        }
        String result = "";
        if (this.elements.size() == 1) {
            result = "The collection " + this.name + " has " + this.elements.size() + " element";
            for (String element : this.elements) {
                result += element + "\n";
            }
        }
        if (this.elements.size() > 1) {
            result = "The collection " + this.name + " has " + this.elements.size() + " elements";
            for (String element : this.elements) {
                result += element + "\n";
            }
        }
        return result;
    }
     */
}
