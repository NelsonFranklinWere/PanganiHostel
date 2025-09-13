package panganihostel;

import java.util.*;
import java.time.LocalDate;

public class HostelManager {
    private List<Room> rooms;
    private List<Student> students;
    private List<Booking> bookings;
    private int nextRoomId = 1;
    private int nextStudentId = 1;
    private int nextBookingId = 1;

    public HostelManager() {
        rooms = new ArrayList<>();
        students = new ArrayList<>();
        bookings = new ArrayList<>();
    }

    // Room management
    public void addRoom(String type, int capacity) {
        rooms.add(new Room(nextRoomId++, type, capacity, true));
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public Room getRoomById(int id) {
        for (Room r : rooms) {
            if (r.getId() == id) return r;
        }
        return null;
    }

    public boolean updateRoom(int id, String type, int capacity, boolean isAvailable) {
        Room r = getRoomById(id);
        if (r != null) {
            r.setType(type);
            r.setCapacity(capacity);
            r.setAvailable(isAvailable);
            return true;
        }
        return false;
    }

    public boolean deleteRoom(int id) {
        Room r = getRoomById(id);
        if (r != null) {
            rooms.remove(r);
            bookings.removeIf(b -> b.getRoomId() == id);
            return true;
        }
        return false;
    }

    // Student management
    public void addStudent(String name, String contact) {
        students.add(new Student(nextStudentId++, name, contact));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public boolean updateStudent(int id, String name, String contact) {
        Student s = getStudentById(id);
        if (s != null) {
            s.setName(name);
            s.setContact(contact);
            return true;
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        Student s = getStudentById(id);
        if (s != null) {
            students.remove(s);
            bookings.removeIf(b -> b.getStudentId() == id);
            return true;
        }
        return false;
    }

    // Booking management
    public boolean createBooking(int studentId, int roomId, LocalDate checkIn, LocalDate checkOut) {
        Room room = getRoomById(roomId);
        Student student = getStudentById(studentId);
        if (room != null && student != null && room.isAvailable()) {
            bookings.add(new Booking(nextBookingId++, studentId, roomId, checkIn, checkOut));
            room.setAvailable(false);
            return true;
        }
        return false;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }
} 