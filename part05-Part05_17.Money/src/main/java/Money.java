
public class Money {

    private final int euros;
    private final int cents;

    public Money(int euros, int cents) {

        if (cents > 99) {
            euros = euros + cents / 100;
            cents = cents % 100;
        }

        this.euros = euros;
        this.cents = cents;
    }

    public int euros() {
        return this.euros;
    }

    public int cents() {
        return this.cents;
    }

    public String toString() {
        String zero = "";
        if (this.cents < 10) {
            zero = "0";
        }

        return this.euros + "." + zero + this.cents + "e";
    }

    public Money plus(Money addition) {
        int totalEuros = this.euros + addition.euros;
        int totalCents = this.cents + addition.cents;

        if (totalCents >= 100) {
            totalEuros += totalCents / 100;
            totalCents = totalCents % 100;
        }
        Money newMoney = new Money(totalEuros, totalCents);
        return newMoney;
    }

    public boolean lessThan(Money compared) {
        if (this.euros < compared.euros) {
            return true;
        }
        if (this.euros > compared.euros) {
            return false;
        }
        return this.cents < compared.cents;
    }

    public Money minus(Money subtrahend) {
        int totalEuros = this.euros - subtrahend.euros;
        int totalCents = this.cents - subtrahend.cents;

        if (totalCents < 0) {
            totalEuros -= 1;
            totalCents += 100;
        }

        if (totalEuros < 0) {
            return new Money(0, 0);
        }

        Money newMoney = new Money(totalEuros, totalCents);
        return newMoney;
    }
}
