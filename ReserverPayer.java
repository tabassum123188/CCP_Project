package CCP;

import java.util.HashMap;
import java.util.Map;

class ReserverPayer {
    private String reserverName;
    private Map<Integer, Reservation> myReservations = new HashMap<>();

    public ReserverPayer(String reserverName) {
        this.reserverName = reserverName;
    }

    public String getReserverName() {
        return reserverName;
    }

    public void addReservation(Reservation reservation) {
        if (reservation != null) {
            myReservations.put(reservation.getReservationNumber(), reservation);
        }
    }

    public void removeReservation(int reservationNumber) {
        if (myReservations.containsKey(reservationNumber)) {
            myReservations.remove(reservationNumber);
        }
    }

    public void listReservations() {
        if (myReservations.isEmpty()) {
            System.out.println("No reservations for " + reserverName);
        } else {
            for (Reservation r : myReservations.values()) {
                System.out.println(r);
            }
        }
    }
}
