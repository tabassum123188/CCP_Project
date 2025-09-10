package CCP;

import java.util.HashMap;
import java.util.Map;

class GuestHouse {
    private Map<Integer, Reservation> reservations = new HashMap<>();

    public void addReservation(Reservation reservation) {
        if (reservation != null) {
            reservations.put(reservation.getReservationNumber(), reservation);
            reservation.getReserver().addReservation(reservation);
            reservation.getRoom().allocateRoom(reservation);
        }
    }

    public String cancelReservation(int reservationNumber) {
        if (reservationNumber <= 0) {
            return "Invalid reservation number!";
        }

        Reservation reservation = reservations.get(reservationNumber);
        if (reservation == null) {
            return "Reservation not found!";
        }

        reservation.getReserver().removeReservation(reservationNumber);
        reservation.getRoom().deallocateRoom(reservation);
        reservations.remove(reservationNumber);

        return "Reservation #" + reservationNumber + " cancelled successfully.";
    }

    public void listReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations available.");
        } else {
            for (Reservation r : reservations.values()) {
                System.out.println(r);
            }
        }
    }
}
