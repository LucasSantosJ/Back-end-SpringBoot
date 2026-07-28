package academy.devdojo.producer;
import academy.devdojo.domain.Producer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ProducerRepository extends JpaRepository<Producer, Long> {
    List<Producer> findByName(String name);

}
