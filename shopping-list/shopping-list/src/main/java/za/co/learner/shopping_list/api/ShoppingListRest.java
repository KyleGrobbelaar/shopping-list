package za.co.learner.shopping_list.api;

import za.co.learner.shopping_list.entities.ShoppingListItem;
import za.co.learner.shopping_list.service.ShoppingListService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;


@RestController
@AllArgsConstructor
@RequestMapping("/shoppingListService")
public class ShoppingListRest {

    private final ShoppingListService shoppingListService;

    @GetMapping("/")
    @Operation(description = "find all")
    public List<ShoppingListItem> findAll() {
        return shoppingListService.findAll();
    }

    @GetMapping(value = "/{id}")
    @Operation(description = "find by id")
    public ShoppingListItem getById(@PathVariable("id") Long id) {
        return shoppingListService.findById(id);
    }

    @GetMapping(value = "/status/{value}")
    @Operation(description = "find by acquired")
    public List<ShoppingListItem> findByAcquired(@PathVariable Boolean value) {
        if (Objects.isNull(value)) {
            throw new RuntimeException("Shoppinglist item not acquired");
        }
        return shoppingListService.findByAcquired(value);
    }

    @PostMapping("/add-item")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(description = "create new shoppinglist item")
    public ShoppingListItem create(@RequestBody ShoppingListItem shoppinglistItem) {
        if (Objects.isNull(shoppinglistItem)) {
            throw new RuntimeException("Shoppinglist item is null");
        }
        return shoppingListService.createShoppingListItem(shoppinglistItem);
    }

    @PatchMapping("/{id}")
    @Operation(description = "update shoppinglist item")
    public ShoppingListItem updateShoppinglistItem(@PathVariable Long id, @RequestBody ShoppingListItem shoppinglistItem) {
        if (Objects.isNull(id)) {
            throw new RuntimeException("Shoppinglist item does not exist");
        }
        return shoppingListService.updateShoppinglistItem(id, shoppinglistItem);
    }

    @DeleteMapping(value = "/{id}")
    @Operation(description = "delete by id")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable("id") Long id) {
        shoppingListService.deleteById(id);
    }

    @PatchMapping("/{id}/cost")
    @Operation(description = "get shoppinglist item cost")
    public ShoppingListItem getShoppingListItemCost(@PathVariable Long id, @RequestBody Float cost) {
        return shoppingListService.getShoppingListItemCost(id, cost);
    }

    @GetMapping("/total/acquired/{value}")
    @Operation(description = "get shoppinglist acquired total")
    public Float getItemTotalCost(@PathVariable Boolean value) {
        return shoppingListService.getAcquiredTotalCost(value);
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public class BadRequestException {}

    @ResponseStatus(HttpStatus.NOT_FOUND)
    public class RequestNotFoundException {}

}
