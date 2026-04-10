public class Numeric<T extends Number> {

    private T num;

    public Numeric(T num) {
        this.num = num;
    }

    public double reciprocal() {
        return 1 / num.doubleValue();
    }

    public double fractional() {
        return num.doubleValue() % 1;
    }

    public boolean absEqual(Numeric<?> other) {
        return Math.abs(num.doubleValue()) ==
               Math.abs(other.num.doubleValue());
    }
}