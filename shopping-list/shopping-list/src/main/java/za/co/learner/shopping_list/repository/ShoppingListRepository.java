package za.co.learner.shopping_list.repository;

import za.co.learner.shopping_list.entities.ShoppingListItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShoppingListRepository extends JpaRepository<ShoppingListItem, Long> {

    Optional<ShoppingListItem> findById(Long id);

    List<ShoppingListItem> findAll();

    List<ShoppingListItem> deleteById(Long id);

    List <ShoppingListItem> updateShoppinglistItem(Long id, ShoppingListItem item);

    List<ShoppingListItem> getShoppingListItemCost(Float cost);

    List<ShoppingListItem> getAcquiredTotalCost(Float cost);

    List<ShoppingListItem> findByAcquired(Boolean value);
}