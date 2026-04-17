public class Main {
    public static void main(String[] args) {
        Sedan mySedan = new Sedan("VolksWagen", "Golf", 2024, "Silver", 4);

      mySedan.accelerate();
        mySedan.accelerate(167);
        mySedan.stop();
        mySedan.setNumberDoors(4);
        mySedan.gas();

        System.out.println("Details: " + mySedan.getDetails());


    }

}
