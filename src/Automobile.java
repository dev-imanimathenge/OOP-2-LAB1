public interface Automobile {
    int MAX_DOORS = 2;
    int MAX_SPEED = 300;

    void operateDoor(int doorNumber, boolean open);
    void toggleHeadlights(boolean on);
    void handbreak(boolean engaged);
    void bluetooth(boolean on);
    double getSpeed();
}
