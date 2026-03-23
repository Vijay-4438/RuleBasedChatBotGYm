package AIBASICCHATBOT.AIBASICCHATBOT.Repository;

import AIBASICCHATBOT.AIBASICCHATBOT.Entity.Gym;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface GymRepository extends JpaRepository<Gym,Long> {
    List<Gym>  findByAreaIgnoreCaseAndPriceLessThanEqual(String area, Double price);
}
