public abstract class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected String color;

    public Vehicle(String make, String model, int year, String color) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    public String getDetails() {
        return year + "Make:  " + make + "Model:  " + model + "Color: " + color ;
    }
}
