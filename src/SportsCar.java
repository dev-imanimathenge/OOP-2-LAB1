public class SportsCar extends Vehicle implements Automobile {
    private int numberofDoors;
    private double currentSpeed;

    public SportsCar(String make, String model, int year, String color, int numberofDoors) {
        super(make, model, year, color);
        this.numberofDoors = numberofDoors;
        this.currentSpeed = 0;
    }
    @Override
    public void accelerate() {
        currentSpeed +=10;
        System.out.println(make + " " + model + " Speed: " + currentSpeed);
    }
    public void accelerate(int speed) {
        currentSpeed += speed;
        System.out.println(make + " " + model + " Speed increased to: " + currentSpeed);
    }
    @Override
    public void stop() {
        currentSpeed = 0;
        System.out.println(make + " " + model + "stopped");
    }
    @Override
    public void gas() {
        System.out.println("The sedan is fuelling up!");
    }
    @Override
    public void operateDoor(int doorNumber, boolean open) {
        System.out.println("Door " + doorNumber + "opened");
    }
        @Override
        public void handbreak ( boolean engage){
            System.out.println("Handbreak " + (engage ? "engaged" : "disengaged"));
        }
        @Override
        public void toggleHeadlights ( boolean on){
            System.out.println("Headlight " + (on ? "on" : "off"));
        }
        @Override
        public void bluetooth ( boolean connect){
            System.out.println("Bluetooth " + (connect ? "connected" : "disconnected"));
        }
        @Override
        public double getSpeed () {
            return currentSpeed;
        }
    public void setNumberDoors(int doors) {
        this.numberofDoors = doors;
    }

    }