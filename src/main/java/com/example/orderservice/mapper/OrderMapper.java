package com.example.orderservice.mapper;

import com.example.orderservice.dto.OrderLineItemsDto;
import com.example.orderservice.dto.OrderRequest;
import com.example.orderservice.dto.OrderResponse;
import com.example.orderservice.model.Order;
import com.example.orderservice.model.OrderLineItems;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public Order toEntity(OrderRequest request) {
        Order order = new Order();
        order.setOrderNumber(request.getOrderNumber());
        order.setOrderLineItemsList(
                request.getOrderLineItemsList().stream()
                        .map(this::toEntity)
                        .toList()
        );
        return order;
    }

    public OrderResponse toResponse(Order order) {
        List<OrderLineItemsDto> items = order.getOrderLineItemsList().stream()
                .map(this::toDto)
                .toList();

        return new OrderResponse(order.getId(), order.getOrderNumber(), items);
    }

    private OrderLineItems toEntity(OrderLineItemsDto dto) {
        OrderLineItems item = new OrderLineItems();
        item.setProductName(dto.getProductName());
        item.setPrice(dto.getPrice());
        item.setQuantity(dto.getQuantity());
        return item;
    }

    private OrderLineItemsDto toDto(OrderLineItems item) {
        OrderLineItemsDto dto = new OrderLineItemsDto();
        dto.setProductName(item.getProductName());
        dto.setPrice(item.getPrice());
        dto.setQuantity(item.getQuantity());
        return dto;
    }
}
