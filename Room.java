package CCP;

import java.util.ArrayList;
import java.util.List;

class Room {
    private int roomNumber;
    private String roomType;
    private List<Reservation> roomReservations = new ArrayList<>();

    public Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }

    public void allocateRoom(Reservation reservation) {
        if (reservation != null && !roomReservations.contains(reservation)) {
            roomReservations.add(reservation);
        }
    }

    public void deallocateRoom(Reservation reservation) {
        if (reservation != null && roomReservations.contains(reservation)) {
            roomReservations.remove(reservation);
        }
    }

    public void listRoomReservations() {
        if (roomReservations.isEmpty()) {
            System.out.println("No reservations in Room " + roomNumber);
        } else {
            for (Reservation r : roomReservations) {
                System.out.println(r);
            }
        }
    }
}
