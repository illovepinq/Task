package lmncrt.orderservice.dto;

import java.math.BigDecimal;

public record ItemResponseDto(
        Long id,
        String itemName,
        BigDecimal itemAmount
) {
}