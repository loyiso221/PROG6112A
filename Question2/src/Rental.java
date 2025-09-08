class Rental {
    private String rentalId;
    private Car car;
    private String customerName;
    private int days;
    private double totalCost;

    public Rental(String rentalId, Car car, String customerName, int days) {
        this.rentalId = rentalId;
        this.car = car;
        this.customerName = customerName;
        this.days = days;
        this.totalCost = car.getDailyRate() * days;
    }

    public String getRentalId() { return rentalId; }
    public Car getCar() { return car; }
    public String getCustomerName() { return customerName; }
    public int getDays() { return days; }
    public double getTotalCost() { return totalCost; }
}
