package CCP;

public class CCPDemo {
    public static void main(String[] args) {
        GuestHouse guestHouse = new GuestHouse();

        ReserverPayer ali = new ReserverPayer("Ali");
        ReserverPayer sara = new ReserverPayer("Sara");

        Room room101 = new Room(101, "Single");
        Room room102 = new Room(102, "Double");

        Reservation r1 = new Reservation(1, "Ali", 101, "10-Sep", "12-Sep", ali, room101);
        Reservation r2 = new Reservation(2, "Sara", 102, "11-Sep", "13-Sep", sara, room102);

        guestHouse.addReservation(r1);
        guestHouse.addReservation(r2);

        System.out.println("All Reservations:");
        guestHouse.listReservations();

        System.out.println("\n" + guestHouse.cancelReservation(1));

        System.out.println("\nRemaining Reservations:");
        guestHouse.listReservations();
    }
}
