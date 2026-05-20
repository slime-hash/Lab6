package com.example.orderservice.dto;

import java.util.List;

public class OrderResponse {

    private Long id;
    private String orderNumber;
    private List<OrderLineItemsDto> orderLineItemsList;

    public OrderResponse(Long id, String orderNumber, List<OrderLineItemsDto> orderLineItemsList) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.orderLineItemsList = orderLineItemsList;
    }

    public Long getId() {
        return id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public List<OrderLineItemsDto> getOrderLineItemsList() {
        return orderLineItemsList;
    }
}
