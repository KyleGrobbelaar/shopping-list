package za.co.learner.shopping_list.service.impl;

import za.co.learner.shopping_list.entities.ShoppingListItem;
import za.co.learner.shopping_list.repository.ShoppingListRepository;
import za.co.learner.shopping_list.service.ShoppingListService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ShoppingListImpl implements ShoppingListService {

    private final ShoppingListRepository shoppingListRepository;

    @Override
    public ShoppingListItem findById(Long id) {
        return shoppingListRepository.findById(id).orElse(null);
    }

    @Override
    public List<ShoppingListItem> findAll() {
        return shoppingListRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        shoppingListRepository.deleteById(id);
    }

    @Override
    public ShoppingListItem createShoppingListItem(ShoppingListItem item) {
        return shoppingListRepository.save(item);
    }

    @Override
    public ShoppingListItem updateShoppinglistItem(Long id, ShoppingListItem item) {
        ShoppingListItem existing = shoppingListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found: " + id));
        existing.setName(item.getName());
        existing.setCost(item.getCost());
        existing.setDescription(item.getDescription());
        return shoppingListRepository.save(existing);
    }

    @Override
    public ShoppingListItem getShoppingListItemCost(Long id, Float cost) {
        ShoppingListItem item = shoppingListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found: " + id));
        item.setCost(cost);
        return shoppingListRepository.save(item);
    }

    @Override
    public List<ShoppingListItem> findByAcquired(Boolean value) {
        return shoppingListRepository.findByAcquired(value);
    }

    @Override
    public Float getAcquiredTotalCost(Boolean value) {
        List<ShoppingListItem> items = shoppingListRepository.findByAcquired(value);

        return items.stream()
                .map(ShoppingListItem::getCost)
                .filter(Objects::nonNull)
                .reduce(0f, Float::sum);
    }
}
