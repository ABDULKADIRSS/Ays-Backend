    package com.ays.Services.Impl;

    import com.ays.Dto.DtoOrder;
    import com.ays.Dto.DtoOrderItem;
    import com.ays.Services.IOrderService;
    import com.ays.entity.Order;
    import com.ays.entity.OrderItem;
    import com.ays.entity.Product;
    import com.ays.entity.User;
    import com.ays.repository.OrderRepository;
    import com.ays.repository.ProductRepository;
    import com.ays.repository.UserRepository;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Service;
    import org.springframework.transaction.annotation.Transactional;

    import java.time.LocalDateTime;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.stream.Collectors;

    @Service
    public class OrderServiceImpl implements IOrderService {

        @Autowired
        private OrderRepository orderRepository;
        @Autowired
        private UserRepository userRepository;
        @Autowired
        private ProductRepository productRepository;

        @Override
        @Transactional
        public DtoOrder save(DtoOrder dtoOrder) {
            User user = userRepository.findById(dtoOrder.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + dtoOrder.getUserId()));

            Order order = new Order();
            order.setUser(user);
            order.setOrderDate(LocalDateTime.now());
            order.setStatus("PENDING");
            order.setItems(new ArrayList<>());

            for (DtoOrderItem itemDto : dtoOrder.getItems()) {
                Product product = productRepository.findById(itemDto.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found with id: " + itemDto.getProductId()));

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setProduct(product);
                orderItem.setQuantity(itemDto.getQuantity());
                orderItem.setPrice(product.getFiyat()); // Assuming Product entity has a getPrice() method

                order.getItems().add(orderItem);
            }

            Order savedOrder = orderRepository.save(order);
            return convertToDto(savedOrder);
        }

        @Override
        public DtoOrder findById(Long id) {
            return orderRepository.findById(id)
                    .map(this::convertToDto)
                    .orElse(null);
        }

        @Override
        public List<DtoOrder> findByUserId(Long userId) {
            return orderRepository.findByUserId(userId).stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
        }

        @Override
        public void deleteById(Long id) {
            orderRepository.deleteById(id);
        }

        private DtoOrder convertToDto(Order order) {
            DtoOrder dtoOrder = new DtoOrder();
            dtoOrder.setUserId(order.getUser().getId());
            
            List<DtoOrderItem> itemDtos = order.getItems().stream().map(orderItem -> {
                DtoOrderItem itemDto = new DtoOrderItem();
                itemDto.setProductId(orderItem.getProduct().getId());
                itemDto.setQuantity(orderItem.getQuantity());
                return itemDto;
            }).collect(Collectors.toList());
            
            dtoOrder.setItems(itemDtos);
            // You might want to add other fields to DtoOrder like orderId, status, orderDate etc.
            return dtoOrder;
        }
    }
