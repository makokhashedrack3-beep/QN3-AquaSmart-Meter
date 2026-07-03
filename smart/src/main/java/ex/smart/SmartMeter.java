
public class SmartMeter {
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    public SmartMeter(String meterId, double initialCredit) {
        this.meterId = meterId;
        this.creditBalance = initialCredit;
        this.valveOpen = true;
    }

    public double loadToken(double amount) {
        if (amount < 0) {
            System.out.println("Invalid amount");
            return creditBalance;
        }
        creditBalance += amount;
        if (!valveOpen) {
            valveOpen = true;
        }
        return creditBalance;
    }

    public boolean recordConsumption(double litres) {
        if (litres < 0) {
            System.out.println("Invalid consumption");
            return false;
        }
        double cost = litres * 50;
        if (creditBalance >= cost) {
            creditBalance -= cost;
            if (creditBalance <= 0) {
                creditBalance = 0;
                valveOpen = false;
            }
            return true;
        }
        valveOpen = false;
        return false;
    }

    public boolean getValveOpen() {
        return valveOpen;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public String getMeterId() {
        return meterId;
    }

    public static void main(String[] args) {
        SmartMeter meter = new SmartMeter("M1", 1000);
        System.out.println("Initial balance: " + meter.getCreditBalance());
        meter.recordConsumption(10);
        System.out.println("Balance after consumption: " + meter.getCreditBalance());
        meter.loadToken(500);
        System.out.println("Balance after load: " + meter.getCreditBalance());
    }
}