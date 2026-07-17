package co.istad.productapisimpledemo.service.order;

import co.istad.productapisimpledemo.dto.order.CreateOrderRequest;
import co.istad.productapisimpledemo.dto.order.OrderResponse;

import java.util.List;

public interface OrderService {
    List<OrderResponse> getAllOrders();
    OrderResponse createOrder(CreateOrderRequest request);
    List<OrderResponse> getAllOrdersByCustomerId(Integer customerId);
}
