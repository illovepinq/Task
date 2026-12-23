package lmncrt.orderservice.service.serviceimpl;

import lmncrt.orderservice.dto.CreateItemsDto;
import lmncrt.orderservice.dto.ItemResponseDto;
import lmncrt.orderservice.entity.ItemsEntity;
import lmncrt.orderservice.repository.ItemsRepository;
import lmncrt.orderservice.service.ItemsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ItemsServiceImpl implements ItemsService {

    private final ItemsRepository itemsRepository;

    @Override
    public ItemResponseDto createItem(CreateItemsDto item) {

        ItemsEntity entity = new ItemsEntity(
                null,
                item.itemName(),
                item.itemAmount()
        );

        ItemsEntity savedItem = itemsRepository.save(entity);

        return new ItemResponseDto(
                savedItem.getId(),
                savedItem.getItemName(),
                savedItem.getItemAmount()
        );
    }
}