package by.zavodchenkov.by.zavodchenkov.repository;

import by.zavodchenkov.by.zavodchenkov.entity.Episode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpisodeRepository extends JpaRepository<Episode,Integer> {
}
