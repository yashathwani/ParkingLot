public class ParkingSpot implements ISpot {
    private String spotId;
    private SpotType spotType;
    private boolean available;
    private Vehicle vehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.available = true;
        this.vehicle = null;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.available = false;
    }

    @Override
    public void removeVehicle() {
        this.vehicle = null;
        this.available = true;
    }

    @Override
    public ISpot getType() {
        return this;
    }

    @Override
    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }
    
}
