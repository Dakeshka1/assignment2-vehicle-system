public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle " + brand + " engine roars to life.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + " engine turned off.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Type: Motorcycle | Has sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}