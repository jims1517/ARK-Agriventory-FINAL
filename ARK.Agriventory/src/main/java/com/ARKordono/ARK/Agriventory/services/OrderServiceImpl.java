package com.project.service.order;

import com.project.dto.order.OrderCreateDTO;
import com.project.dto.order.OrderDTO;
import com.project.entity.Order;
import com.project.mapper.OrderMapper;
import com.project.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repo;

    @Override
    public OrderDTO createOrder(OrderCreateDTO dto) {
        Order order = OrderMapper.toEntity(dto);
        return OrderMapper.toDTO(repo.save(order));
    }

    @Override
    public OrderDTO getOrder(Long id) {
        return OrderMapper.toDTO(
                repo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"))
        );
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        return OrderMapper.toDTOList(repo.findAll());
    }
}
