package com.sai.EcomBackend.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {


}
