package com.example.orderservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class OrderRequest {

    @NotBlank(message = "Order number must not be blank")
    private String orderNumber;

    @Valid
    @NotEmpty(message = "Order must contain at least one line item")
    private List<OrderLineItemsDto> orderLineItemsList;

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public List<OrderLineItemsDto> getOrderLineItemsList() {
        return orderLineItemsList;
    }

    public void setOrderLineItemsList(List<OrderLineItemsDto> orderLineItemsList) {
        this.orderLineItemsList = orderLineItemsList;
    }
}
