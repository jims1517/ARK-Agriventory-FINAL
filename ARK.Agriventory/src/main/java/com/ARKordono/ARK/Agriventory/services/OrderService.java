package com.project.service.order;

import com.project.dto.order.OrderCreateDTO;
import com.project.dto.order.OrderDTO;

import java.util.List;

public interface OrderService {
    OrderDTO createOrder(OrderCreateDTO dto);
    OrderDTO getOrder(Long id);
    List<OrderDTO> getAllOrders();
}
