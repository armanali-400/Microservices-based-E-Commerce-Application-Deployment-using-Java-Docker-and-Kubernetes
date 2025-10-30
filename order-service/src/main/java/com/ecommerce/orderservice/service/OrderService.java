package com.ecommerce.orderservice.service;
import com.ecommerce.orderservice.dto.OrderRequest;
import com.ecommerce.orderservice.entity.OrderEntity;
import java.util.List;

public interface OrderService {
  OrderEntity placeOrder(OrderRequest request);
  List<OrderEntity> listOrders();
  List<OrderEntity> listOrdersByUser(Long userId);
}