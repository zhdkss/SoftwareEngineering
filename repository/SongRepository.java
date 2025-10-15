package kz.midterm.spotifyCopy.repository;

import kz.midterm.spotifyCopy.Entity.SongEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SongRepository extends JpaRepository<SongEntity, Long> {
}
