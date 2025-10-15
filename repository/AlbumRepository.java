package kz.midterm.spotifyCopy.repository;

import kz.midterm.spotifyCopy.Entity.AlbumEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlbumRepository extends JpaRepository<AlbumEntity,Long> {
}
