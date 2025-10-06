public class Cart implements HotelService {
    private int numberOfCarts;

    public void requestCart(int numberOfCarts) {
        this.numberOfCarts = numberOfCarts;
        System.out.println("Cart service requested for " + numberOfCarts + " cart(s).");
    }

    @Override
    public void performService() {
        System.out.println("Luggage cart service completed.");
    }
}