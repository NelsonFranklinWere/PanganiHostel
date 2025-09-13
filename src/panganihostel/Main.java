package panganihostel;

import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        HostelManager manager = new HostelManager();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Pangani Hostel Management System ---");
            System.out.println("1. Add Room");
            System.out.println("2. View All Rooms");
            System.out.println("3. Update Room");
            System.out.println("4. Delete Room");
            System.out.println("5. Add Student");
            System.out.println("6. View All Students");
            System.out.println("7. Update Student");
            System.out.println("8. Delete Student");
            System.out.println("9. Create Booking");
            System.out.println("10. View All Bookings");
            System.out.println("11. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter room type: ");
                    String type = scanner.nextLine();
                    System.out.print("Enter capacity: ");
                    int capacity = scanner.nextInt();
                    scanner.nextLine();
                    manager.addRoom(type, capacity);
                    System.out.println("Room added successfully.");
                    break;
                case 2:
                    List<Room> rooms = manager.getAllRooms();
                    if (rooms.isEmpty()) {
                        System.out.println("No rooms found.");
                    } else {
                        for (Room r : rooms) {
                            System.out.println(r);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter room ID to update: ");
                    int updateRoomId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new type: ");
                    String newType = scanner.nextLine();
                    System.out.print("Enter new capacity: ");
                    int newCapacity = scanner.nextInt();
                    System.out.print("Is available (true/false): ");
                    boolean isAvailable = scanner.nextBoolean();
                    scanner.nextLine();
                    if (manager.updateRoom(updateRoomId, newType, newCapacity, isAvailable)) {
                        System.out.println("Room updated successfully.");
                    } else {
                        System.out.println("Room not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter room ID to delete: ");
                    int deleteRoomId = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.deleteRoom(deleteRoomId)) {
                        System.out.println("Room deleted successfully.");
                    } else {
                        System.out.println("Room not found.");
                    }
                    break;
                case 5:
                    System.out.print("Enter student name: ");
                    String studentName = scanner.nextLine();
                    System.out.print("Enter student contact: ");
                    String studentContact = scanner.nextLine();
                    manager.addStudent(studentName, studentContact);
                    System.out.println("Student added successfully.");
                    break;
                case 6:
                    List<Student> students = manager.getAllStudents();
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;
                case 7:
                    System.out.print("Enter student ID to update: ");
                    int updateStudentId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newStudentName = scanner.nextLine();
                    System.out.print("Enter new contact: ");
                    String newStudentContact = scanner.nextLine();
                    if (manager.updateStudent(updateStudentId, newStudentName, newStudentContact)) {
                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 8:
                    System.out.print("Enter student ID to delete: ");
                    int deleteStudentId = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.deleteStudent(deleteStudentId)) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                case 9:
                    System.out.print("Enter student ID: ");
                    int studentId = scanner.nextInt();
                    System.out.print("Enter room ID: ");
                    int roomId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter check-in date (YYYY-MM-DD): ");
                    String checkInStr = scanner.nextLine();
                    System.out.print("Enter check-out date (YYYY-MM-DD): ");
                    String checkOutStr = scanner.nextLine();
                    LocalDate checkIn = LocalDate.parse(checkInStr);
                    LocalDate checkOut = LocalDate.parse(checkOutStr);
                    if (manager.createBooking(studentId, roomId, checkIn, checkOut)) {
                        System.out.println("Booking created successfully.");
                    } else {
                        System.out.println("Booking failed. Check student/room ID or room availability.");
                    }
                    break;
                case 10:
                    List<Booking> bookings = manager.getAllBookings();
                    if (bookings.isEmpty()) {
                        System.out.println("No bookings found.");
                    } else {
                        for (Booking b : bookings) {
                            System.out.println(b);
                        }
                    }
                    break;
                case 11:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
} 