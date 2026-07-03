public class Main {
    public static void main(String[] args) {

        SmartMeter meter = new SmartMeter("M001", 500);

        System.out.println("Initial Balance: " + meter.getCreditBalance());

        meter.recordConsumption(5); // Cost = 250

        System.out.println("Balance after consumption: " + meter.getCreditBalance());

        meter.recordConsumption(10); // Cost = 500

        System.out.println("Balance: " + meter.getCreditBalance());
        System.out.println("Valve Open: " + meter.isValveOpen());

        meter.loadToken(1000);

        System.out.println("Balance after loading token: " + meter.getCreditBalance());
        System.out.println("Valve Open: " + meter.isValveOpen());
    }
}