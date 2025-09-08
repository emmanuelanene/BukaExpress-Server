package com.emmanuelanene.BukaExpress.order.services;

import com.emmanuelanene.BukaExpress.enums.OrderStatus;
import com.emmanuelanene.BukaExpress.order.dtos.OrderDTO;
import com.emmanuelanene.BukaExpress.order.dtos.OrderItemDTO;
import com.emmanuelanene.BukaExpress.response.Response;
import org.springframework.data.domain.Page;

import java.util.List;

public interface OrderService {

    Response<?> placeOrderFromCart();
    Response<OrderDTO> getOrderById(Long id);
    Response<Page<OrderDTO>> getAllOrders(OrderStatus orderStatus, int page, int size);
    Response<List<OrderDTO>> getOrdersOfUser();
    Response<OrderItemDTO> getOrderItemById(Long orderItemId);
    Response<OrderDTO> updateOrderStatus(OrderDTO orderDTO);
    Response<Long> countUniqueCustomers();
}
