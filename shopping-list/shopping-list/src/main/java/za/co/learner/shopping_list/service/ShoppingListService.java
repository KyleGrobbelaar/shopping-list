package za.co.learner.shopping_list.service;

import za.co.learner.shopping_list.entities.ShoppingListItem;

import java.util.List;

public interface ShoppingListService {

    ShoppingListItem findById(Long id);

    List<ShoppingListItem> findAll();

    void deleteById(Long id);

    ShoppingListItem createShoppingListItem(ShoppingListItem item);

    List<ShoppingListItem> findByAcquired(Boolean value);

    ShoppingListItem updateShoppinglistItem(Long id, ShoppingListItem item);

    Float getAcquiredTotalCost(Boolean value);

    ShoppingListItem getShoppingListItemCost(Long id, Float cost);
}
