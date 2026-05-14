import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/artists")
public class ArtistController {

    // In-memory list to act as our database for now
    private List<Artist> artists = new ArrayList<>(Arrays.asList(
        new Artist(1, "Sarah Glam", Arrays.asList("Bridal", "Minimalist"), true, 20.0, "Expert in North Indian Bridal."),
        new Artist(2, "Mike Effects", Arrays.asList("SFX", "Editorial"), false, 35.0, "Film industry veteran.")
    ));

    // 1. Get ALL artists (For the main directory)
    @GetMapping
    public List<Artist> getAllArtists() {
        return artists;
    }

    // 2. Get ONLY Online artists (The "Call Now" list)
    @GetMapping("/online")
    public List<Artist> getOnlineArtists() {
        return artists.stream()
                      .filter(Artist::isOnline)
                      .collect(Collectors.toList());
    }

    // 3. Toggle Online/Offline Status
    @PutMapping("/{id}/status")
    public String toggleStatus(@PathVariable int id, @RequestParam boolean online) {
        for (Artist a : artists) {
            if (a.getId() == id) {
                a.setOnline(online);
                return a.getName() + " is now " + (online ? "Online" : "Offline");
            }
        }
        return "Artist not found";
    }
}