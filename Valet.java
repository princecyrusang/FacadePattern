public class Valet implements HotelService {
    private String plateNumber;

    public void pickUpVehicle(String plateNumber) {
        this.plateNumber = plateNumber;
        System.out.println("Valet is picking up vehicle with plate number: " + plateNumber);
    }

    @Override
    public void performService() {
        System.out.println("Vehicle service completed for plate: " + plateNumber);
    }
}