class Car extends Vehicle {
    private int seats;
    private String fuelType;

    public Car(String id, String brand, String model, double dailyRate, int seats, String fuelType) {
        super(id, brand, model, dailyRate); // Calls Vehicle constructor
        this.seats = seats;
        this.fuelType = fuelType;
    }

    public int getSeats() { return seats; }
    public String getFuelType() { return fuelType; }
}
