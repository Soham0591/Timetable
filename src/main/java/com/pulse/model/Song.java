package com.pulse.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "songs")
@Data // This automatically creates setAlbum and setDuration
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "song_id")
    @JsonProperty("song_id")
    private Long id;

    private String title;
    private String artist;

    // Add these two lines to fix the red errors in your controller:
    private String album;
    private Integer duration;

    @Column(name = "audio_path")
    @JsonProperty("audio_path")
    private String audioPath;

    @Column(name = "cover_path")
    @JsonProperty("cover_path")
    private String coverPath;
}