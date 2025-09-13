package panganihostel;

import java.time.LocalDate;

public class Booking {
    private int id;
    private int studentId;
    private int roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Booking(int id, int studentId, int roomId, LocalDate checkIn, LocalDate checkOut) {
        this.id = id;
        this.studentId = studentId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }
    public LocalDate getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }

    @Override
    public String toString() {
        return "Booking ID: " + id + ", Student ID: " + studentId + ", Room ID: " + roomId + ", Check-In: " + checkIn + ", Check-Out: " + checkOut;
    }
} 