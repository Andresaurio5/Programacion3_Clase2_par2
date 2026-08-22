package com.unifranz.programaciontres.infrastructure.persistence;

import com.unifranz.programaciontres.domain.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    List<Musica> findByGenIgnoreCase(String gen);
}