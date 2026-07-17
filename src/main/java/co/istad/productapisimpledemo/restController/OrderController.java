package co.istad.productapisimpledemo.restController;

import co.istad.productapisimpledemo.dto.order.CreateOrderRequest;
import co.istad.productapisimpledemo.dto.order.OrderResponse;
import co.istad.productapisimpledemo.service.order.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{customerId}")
    public List<OrderResponse> getOrdersByCustomerId(@PathVariable Integer customerId) {
        return orderService.getAllOrdersByCustomerId(customerId);
    }

    @PostMapping
    public OrderResponse createOrder(@RequestBody CreateOrderRequest orderRequest) {
        return orderService.createOrder(orderRequest);
    }

}
