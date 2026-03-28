package com.pulse.repository;

import com.pulse.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {
    // JpaRepository gives us findAll(), save(), etc. automatically
}