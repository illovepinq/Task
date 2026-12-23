package lmncrt.orderservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateItemsDto(

        @NotBlank(message = "Название товара не должно быть пустым")
        String itemName,

        @NotNull(message = "Укажите цену товара")
        @Positive(message = "Цена должна быть больше нуля")
        BigDecimal itemAmount

) {
}