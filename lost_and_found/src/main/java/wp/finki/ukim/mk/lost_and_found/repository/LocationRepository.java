package wp.finki.ukim.mk.lost_and_found.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import wp.finki.ukim.mk.lost_and_found.model.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {
}
