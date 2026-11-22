import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SalesContract extends Contract{
    private BigDecimal salesTax = this.getVehicle().getPrice().multiply(new BigDecimal("0.05")).setScale(2, RoundingMode.HALF_UP);
    private BigDecimal recordingFee = new BigDecimal(100);
    private BigDecimal processingFee = (this.getVehicle().getPrice().compareTo(new BigDecimal(10000)) == -1 ? new BigDecimal(295) : new BigDecimal(495));
    private BigDecimal annualRate = (this.getVehicle().getPrice().compareTo(new BigDecimal(10000)) >= 0) ? new BigDecimal("0.0425") : new BigDecimal("0.0525");
    private BigDecimal numMonths = (this.getVehicle().getPrice().compareTo(new BigDecimal(10000)) >= 0) ? new BigDecimal(48) : new BigDecimal(24);
    private Boolean isFinancing;

    public SalesContract(LocalDate date, String name, String email, Vehicle vehicle, Boolean isFinancing) {
        super(date, name, email, vehicle);
        this.isFinancing = isFinancing;
    }

    public BigDecimal getSalesTax() {
        return salesTax;
    }

    public void setSalesTax(BigDecimal salesTax) {
        this.salesTax = salesTax;
    }

    public BigDecimal getRecordingFee() {
        return recordingFee;
    }

    public void setRecordingFee(BigDecimal recordingFee) {
        this.recordingFee = recordingFee;
    }

    public BigDecimal getProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(BigDecimal processingFee) {
        this.processingFee = processingFee;
    }

    public BigDecimal getAnnualRate() {
        return annualRate;
    }

    public void setAnnualRate(BigDecimal annualRate) {
        this.annualRate = annualRate;
    }

    public Boolean getFinancing() {
        return isFinancing;
    }

    public void setFinancing(Boolean financing) {
        isFinancing = financing;
    }

    @Override
    public BigDecimal getTotalPrice(){
        return this.getVehicle().getPrice().add(salesTax).add(recordingFee).add(processingFee);
    }

    @Override
    public BigDecimal getMonthlyPayment(){
        if(!isFinancing){
            return BigDecimal.ZERO;
        }else{
            MathContext mc = new MathContext(20);
            BigDecimal r = annualRate.divide(BigDecimal.valueOf(12), mc);
            // Standard loan amortization formula
            // (1 + r)^-n  =  1 / (1 + r)^n
            BigDecimal discount = BigDecimal.ONE.divide(BigDecimal.ONE.add(r).pow(numMonths.intValueExact(), mc), mc);

            BigDecimal denominator = BigDecimal.ONE.subtract(discount);

            return getTotalPrice()
                    .multiply(r)
                    .divide(denominator, 2, RoundingMode.HALF_UP);
        }
    }
}
