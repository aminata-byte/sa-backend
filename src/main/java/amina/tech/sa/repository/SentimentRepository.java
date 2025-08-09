package amina.tech.sa.repository;

import amina.tech.sa.entities.Sentiment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SentimentRepository extends JpaRepository<Sentiment, Integer> {

}
