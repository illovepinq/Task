package lmncrt.orderservice.service;


import jakarta.validation.Valid;
import lmncrt.orderservice.dto.OrdersDto;
import lmncrt.orderservice.dto.PatchOrderDto;
import lmncrt.orderservice.entity.ItemsEntity;
import lmncrt.orderservice.entity.OrdersEntity;
import lmncrt.orderservice.entity.OrdersIdempotencyEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface OrderService {

    Page<OrdersDto> getOrders(PageRequest pageRequest);

    BigDecimal calculateTotalAmount(List<ItemsEntity> items);

    OrdersDto findById(UUID id);

    List<OrdersDto> findAllOrdersByUserId(Long id);

    OrdersDto createOrder(UUID idempotencyKey, OrdersDto order);

    public OrdersDto patchOrder(
            UUID idempotencyKey,
            UUID id,
            @Valid PatchOrderDto patch
    );

}
