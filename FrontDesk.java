public class FrontDesk {
    private Valet valet;
    private HouseKeeping houseKeeping;
    private Cart cart;

    public FrontDesk() {
        valet = new Valet();
        houseKeeping = new HouseKeeping();
        cart = new Cart();
    }

    public void requestValet(String plateNumber) {
        System.out.println("\n[FrontDesk] Forwarding valet request...");
        valet.pickUpVehicle(plateNumber);
        valet.performService();
    }

    public void requestCleaning(int roomNumber) {
        System.out.println("\n[FrontDesk] Forwarding housekeeping request...");
        houseKeeping.cleanRoom(roomNumber);
        houseKeeping.performService();
    }

    public void requestCartService(int numberOfCarts) {
        System.out.println("\n[FrontDesk] Forwarding cart service request...");
        cart.requestCart(numberOfCarts);
        cart.performService();
    }
}