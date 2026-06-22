abstract class AbstractStudent {
    protected String name;
    public abstract double calculateFee();
}

class Undergraduate extends AbstractStudent {
    @Override
    public double calculateFee() {
        return 27000.00;
    }
}
class Graduate extends AbstractStudent {
    @Override
    public double calculateFee() {
        return 30000.00;
    }
}
