public class Counter {
    private int startValue;

    public Counter(int startValue) {
        this.startValue = startValue;
    }
    public Counter() {
        this.startValue = 0;
    }
    public int value() {
        return startValue;
    }
    public void increase() {
        if (startValue >= 0) {
            startValue += 1;
        }
    }
    public void increase(int increaseBy) {
        if (startValue >= 0) {
            if (increaseBy >= 0) {
                startValue += increaseBy;
            }
        }
    }
    public void decrease() {
        if (startValue >= 0) {
            startValue -= 1;
        }
    }
    public void decrease(int decreaseBy) {
        if (startValue >= 0) {
            if (decreaseBy >= 0) {
                startValue -= decreaseBy;
            }
        }
    }
}
