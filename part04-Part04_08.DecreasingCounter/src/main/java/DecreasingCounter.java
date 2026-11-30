
public class DecreasingCounter { // class
    private int value;  // an object variable (field) for storing the value of the counter

    public DecreasingCounter(int initialValue) { // constructor
        this.value = initialValue; // assigned parameter to field
    }

    public void printValue() { // object method
        // Do not change this code!
        System.out.println("value: " + this.value);
    }

    public void decrement() { // object method
        if (this.value != 0) {
            this.value = this.value -1;
        }
    }

    public void reset() {
        this.value = 0;
    }



    // the other methods go here
}
