import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDate;


public class LeaseContract extends Contract{
    private BigDecimal endValue = this.getVehicle().getPrice().divide(BigDecimal.valueOf(2)).setScale(2, RoundingMode.HALF_UP);
    private BigDecimal leaseFee = this.getVehicle().getPrice().multiply(new BigDecimal("0.07")).setScale(2, RoundingMode.HALF_UP);
    private BigDecimal rate = new BigDecimal("0.04");
    private BigDecimal numMonths = new BigDecimal(36);

    public LeaseContract(LocalDate date, String name, String email, Vehicle vehicle) {
        super(date, name, email, vehicle);
    }

    public BigDecimal getEndValue() {
        return endValue;
    }

    public void setEndValue(BigDecimal endValue) {
        this.endValue = endValue;
    }

    public BigDecimal getLeaseFee() {
        return leaseFee;
    }

    public void setLeaseFee(BigDecimal leaseFee) {
        this.leaseFee = leaseFee;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getNumMonths() {
        return numMonths;
    }

    public void setNumMonths(BigDecimal numMonths) {
        this.numMonths = numMonths;
    }

    @Override
    public BigDecimal getTotalPrice(){
        return endValue.add(leaseFee);
    }

    @Override
    public BigDecimal getMonthlyPayment(){
        MathContext mc = new MathContext(20);

        // Standard loan amortization formula
        // payment = P × r / (1 − (1 + r)^(−n))
        // BigDecimal.pow() doesn't accept negative exponents, so (1 + r)^(−n)
        // is computed as 1 / (1 + r)^n instead.
        BigDecimal r = rate.divide(BigDecimal.valueOf(12), mc);
        BigDecimal inverseGrowth = BigDecimal.ONE.divide(BigDecimal.ONE.add(r).pow(numMonths.intValueExact(), mc), mc);
        BigDecimal denominator = BigDecimal.ONE.subtract(inverseGrowth);

        return getTotalPrice()
                .multiply(r)
                .divide(denominator, 2, RoundingMode.HALF_UP);
    }
}
