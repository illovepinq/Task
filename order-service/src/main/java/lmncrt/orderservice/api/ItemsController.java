package lmncrt.orderservice.api;

import jakarta.validation.Valid;
import lmncrt.orderservice.dto.CreateItemsDto;
import lmncrt.orderservice.dto.ItemResponseDto;
import lmncrt.orderservice.service.ItemsService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/items")
@AllArgsConstructor
public class ItemsController {

    private final ItemsService itemsService;

    @PostMapping
    public ResponseEntity<ItemResponseDto> createItem(
            @Valid @RequestBody CreateItemsDto item
    ) {
        ItemResponseDto createdItem = itemsService.createItem(item);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdItem);
    }
}