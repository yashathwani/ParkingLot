public interface ISpot {
    boolean isAvailable();

    void assignVehicle(Vehicle vehicle);

    void removeVehicle();

    ISpot getType();
    Vehicle getVehicle();
}
