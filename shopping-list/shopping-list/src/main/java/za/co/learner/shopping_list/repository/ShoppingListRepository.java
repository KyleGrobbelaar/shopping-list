package za.co.learner.shopping_list.repository;

import za.co.learner.shopping_list.entities.ShoppingListItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShoppingListRepository extends JpaRepository<ShoppingListItem, Long> {

    List<ShoppingListItem> findByAcquired(Boolean value);
}
