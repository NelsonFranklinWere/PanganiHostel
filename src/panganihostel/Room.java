package panganihostel;

public class Room {
    private int id;
    private String type;
    private int capacity;
    private boolean isAvailable;

    public Room(int id, String type, int capacity, boolean isAvailable) {
        this.id = id;
        this.type = type;
        this.capacity = capacity;
        this.isAvailable = isAvailable;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return "ID: " + id + ", Type: " + type + ", Capacity: " + capacity + ", Available: " + isAvailable;
    }
} 