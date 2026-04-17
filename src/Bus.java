public class Bus extends Vehicle {
    protected int passengersize;

    public Bus(String make, String model, int year, String color, int passengersize) {
        super(make, model, year, color);
        this.passengersize = passengersize;
    }
    @Override
    public void accelerate() {
        System.out.println(make + " " + model + "Speed increasing!");
    }

    @Override
    public void stop() {
        System.out.println(make + " " + model + "Stopping!");
    }
    @Override
    public void gas() {
        System.out.println("The bus is fuelling up!");
    }
}

