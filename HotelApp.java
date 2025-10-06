public class HotelApp {
    public static void main(String[] args) {
        FrontDesk frontDesk = new FrontDesk();

        System.out.println("=== Welcome to the Simplified Hotel Management System ===");

        frontDesk.requestValet("XYZ-1234");
        frontDesk.requestCleaning(305);
        frontDesk.requestCartService(2);

        System.out.println("\n=== Thank you for using our hotel services! ===");
    }
}