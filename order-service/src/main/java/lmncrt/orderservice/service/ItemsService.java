package lmncrt.orderservice.service;

import lmncrt.orderservice.dto.CreateItemsDto;
import lmncrt.orderservice.dto.ItemResponseDto;

public interface ItemsService {

    ItemResponseDto createItem(CreateItemsDto item);
}