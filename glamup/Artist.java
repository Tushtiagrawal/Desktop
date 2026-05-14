import java.util.List;

public class Artist {
    private int id;
    private String name;
    private List<String> specialties;
    private boolean isOnline;
    private double hourlyRate;
    private String bio;

    // Constructor
    public Artist(int id, String name, List<String> specialties, boolean isOnline, double hourlyRate, String bio) {
        this.id = id;
        this.name = name;
        this.specialties = specialties;
        this.isOnline = isOnline;
        this.hourlyRate = hourlyRate;
        this.bio = bio;
    }

    // Getters and Setters
    public int getId() { return id; }
    public boolean isOnline() { return isOnline; }
    public void setOnline(boolean online) { isOnline = online; }
    public String getName() { return name; }
    // ... add other getters/setters as needed
}
