package com.pulse.controller;

import com.pulse.model.Song;
import com.pulse.repository.SongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api") // Base path for everything in this controller
@CrossOrigin(origins = "*")
public class SongController {

    @Autowired
    private SongRepository songRepository;

    // This handles: GET http://localhost:8080/api/songs
    @GetMapping("/songs")
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    // This handles: POST http://localhost:8080/api/admin/add-song
    @PostMapping("/admin/add-song")
    public ResponseEntity<?> addSong(
            @RequestParam("title") String title,
            @RequestParam("artist") String artist,
            @RequestParam("album") String album,
            @RequestParam("duration") Integer duration,
            @RequestParam("cover") MultipartFile coverFile, // Changed "coverFile" to "cover" to match HTML
            @RequestParam("audio") MultipartFile audioFile  // Changed "audioFile" to "audio" to match HTML
    ) {
        try {
            // Use your existing logic to save the files...
            String audioName = System.currentTimeMillis() + "_" + audioFile.getOriginalFilename();
            String coverName = System.currentTimeMillis() + "_" + coverFile.getOriginalFilename();

            Path uploadPath = Paths.get("src/main/resources/static/uploads/");
            Files.copy(audioFile.getInputStream(), uploadPath.resolve(audioName), StandardCopyOption.REPLACE_EXISTING);
            Files.copy(coverFile.getInputStream(), uploadPath.resolve(coverName), StandardCopyOption.REPLACE_EXISTING);

            Song song = new Song();
            song.setTitle(title);
            song.setArtist(artist);
            song.setAlbum(album);
            song.setDuration(duration);
            song.setAudioPath("/uploads/" + audioName);
            song.setCoverPath("/uploads/" + coverName);

            songRepository.save(song);

            return ResponseEntity.ok(Map.of("message", "Song deployed successfully!"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }

    }
}