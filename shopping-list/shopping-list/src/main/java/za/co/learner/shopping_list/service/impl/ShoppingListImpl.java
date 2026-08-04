package za.co.learner.shoppling_list.service.impl;

import za.co.learner.shoppling_list.entities.ShoppingListItem;
import za.co.learner.shoppling_list.repository.ShoppingListRepository;
import za.co.learner.shoppling_list.service.ShoppingListService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ShoppingListImpl implements ShoppingListService {

    private final ShoppingListRepository shoppingListRepository;

    @Override
    public ShoppingListItem findById(Long id) {
        if (shoppingListRepository.findById( id ).isPresent()) {
            return shoppingListRepository.findById( id ).get();
        }
        return null;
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
    public ShoppingListItem updateShoppinglistItem(Long id, ShoppingListItem item){
        ShoppingListItem existing = getItem(id);
        existing.setName(item.getName());
        existing.setCost(item.getCost());
        existing.setDescription(item.getDescription());
        return shoppingListRepository.save(existing);
    }

    @Override
    public ShoppingListItem getShoppingListItemCost(Long id, Float cost){
        ShoppingListItem item = shoppingListRepository.findById(id);
        item.setCost(cost);
        return shoppingListRepository.save(item);
    }

    @Override
    public ShoppingListItem findByAcquired(Boolean value){
        return shoppingListRepository.findByAcquired(value);
    }
 
    @Override
    public ShoppingListItem getAcquiredTotalCost(Boolean value, Float cost){
        ShoppingListItem item = shoppingListRepository.findByAcquired(value);
        item.setAcquired(true);
        return shoppingListRepository.sum(item);
    }


}