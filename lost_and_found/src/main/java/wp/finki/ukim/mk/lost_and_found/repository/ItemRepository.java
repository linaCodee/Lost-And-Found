package wp.finki.ukim.mk.lost_and_found.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import wp.finki.ukim.mk.lost_and_found.model.Item;

@Repository
public interface ItemRepository extends JpaSpecificationRepository<Item, Long> {
}
