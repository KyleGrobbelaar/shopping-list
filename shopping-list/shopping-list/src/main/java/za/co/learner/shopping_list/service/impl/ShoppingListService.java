package com.example.todo_backend.service;

import com.example.todo_backend.entities.ShoppingListItem;

import java.util.List;

public interface ShoppingListService {

    ShoppingListItem findById(Long id);

    List<ShoppingListItem> findAll();  

    void deleteById(Long id);

    ShoppingListItem createShoppingListItem( ShoppingListItem item );

    ShoppingListItem findByAcquired( Boolean value);

    ShoppingListItem updateShoppinglistItem( Long id, ShoppingListItem item );

    ShoppingListItem getAcquiredTotalCost( Long id, Float cost );

    ShoppingListItem getShoppingListItemCost ( Long id, Float cost );
}
