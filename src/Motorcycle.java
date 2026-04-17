public class Motorcycle extends Vehicle {
    private String engineType;

    public Motorcycle(String make, String model, int year, String color, String engineType) {
       super(make, model, year, color);
       this.engineType = engineType;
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
        System.out.println("The motorcycle is fuelling up!");
    }

}
