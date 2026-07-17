package co.istad.productapisimpledemo.service.order;

import co.istad.productapisimpledemo.dto.order.CreateOrderRequest;
import co.istad.productapisimpledemo.dto.order.OrderItemResponse;
import co.istad.productapisimpledemo.dto.order.OrderResponse;
import co.istad.productapisimpledemo.entity.Order;
import co.istad.productapisimpledemo.entity.OrderLine;
import co.istad.productapisimpledemo.entity.OrderStatus;
import co.istad.productapisimpledemo.mapper.OrderMapper;
import co.istad.productapisimpledemo.repository.OrderRepository;
import co.istad.productapisimpledemo.repository.ProductRepository;
import co.istad.productapisimpledemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    public OrderResponse createOrder(CreateOrderRequest request) {
//        mapping
        Order order = orderMapper.toEntity(request);
        order.setOrderedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
//        1. validation on customer existence
        var customer = userRepository.findById(request.customerId())
                .orElseThrow(() -> new NoSuchElementException("-> Customer with id = " + request.customerId() + "is not found..!"));
        order.setUser(customer);

//        2. validation on order items
        var orderLines = request.items().stream()
                .map(item -> {
                   var product = productRepository.findById(item.productId())
                           .orElseThrow(() -> new NoSuchElementException("-> Product with id = " + item.productId() + "is not found..!"));
                   if (!product.getIsAvailable())
                       throw new NoSuchElementException("-> Product with id = " + item.productId() + "is not available..!");

                   product.setQty(product.getQty() - item.qty());
                   var orderLine = new OrderLine();
                   orderLine.setProduct(product);
                   orderLine.setUnitPrice(product.getPrice());
                   orderLine.setQty(item.qty());
                   orderLine.setOrder(order);

                   return orderLine;

                }).toList();

        order.setItems(orderLines);

        BigDecimal discount = request.discount() == null ? BigDecimal.ZERO : request.discount();

        BigDecimal subTotal = orderLines.stream()
                .map(line -> line.getUnitPrice().multiply(BigDecimal.valueOf(line.getQty())))
                .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));

        BigDecimal total = subTotal.subtract(discount);
        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);
//        return new OrderResponse(
//                savedOrder.getId(),
//                customer.getId(),
//                customer.getEmail(),
//                savedOrder.getStatus(),
//                subTotal,
//                discount,
//                total,
//                savedOrder.getOrderedAt(),
//                savedOrder.getItems().stream()
//                        .map(item -> new OrderItemResponse(
//                                item.getId(),
//                                item.getProduct().getName(),
//                                item.getProduct().getThumbnail(),
//                                item.getQty(),
//                                item.getUnitPrice(),
//                                item.getUnitPrice().multiply(BigDecimal.valueOf(
//                                        item.getQty()
//                                ))
//                        )).toList()
//        );
    }


    @Override
    public List<OrderResponse> getAllOrdersByCustomerId(Integer customerId) {
        return List.of();
    }
}
