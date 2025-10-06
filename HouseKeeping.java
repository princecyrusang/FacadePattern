public class HouseKeeping implements HotelService {
    private int roomNumber;

    public void cleanRoom(int roomNumber) {
        this.roomNumber = roomNumber;
        System.out.println("Housekeeping is cleaning room number: " + roomNumber);
    }

    @Override
    public void performService() {
        System.out.println("Cleaning service completed for room: " + roomNumber);
    }
}