package CCP;

class Reservation {
    private int reservationNumber;
    private String guestName;
    private int roomNumber;
    private String startDate;
    private String endDate;
    private ReserverPayer reserver;
    private Room room;

    public Reservation(int reservationNumber, String guestName, int roomNumber,
                       String startDate, String endDate, ReserverPayer reserver, Room room) {
        this.reservationNumber = reservationNumber;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reserver = reserver;
        this.room = room;
    }

    public int getReservationNumber() { return reservationNumber; }
    public String getGuestName() { return guestName; }
    public int getRoomNumber() { return roomNumber; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public ReserverPayer getReserver() { return reserver; }
    public Room getRoom() { return room; }

    @Override
    public String toString() {
        return "Reservation #" + reservationNumber +
                " [Guest: " + guestName +
                ", Room: " + roomNumber +
                ", Dates: " + startDate + " to " + endDate + "]";
    }
}
