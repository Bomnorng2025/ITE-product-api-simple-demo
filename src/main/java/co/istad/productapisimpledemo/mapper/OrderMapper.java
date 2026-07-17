package co.istad.productapisimpledemo.mapper;

import co.istad.productapisimpledemo.dto.order.CreateOrderRequest;
import co.istad.productapisimpledemo.dto.order.OrderItemResponse;
import co.istad.productapisimpledemo.dto.order.OrderResponse;
import co.istad.productapisimpledemo.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "customerId", source = "user.id")
    @Mapping(target = "customerName", source = "user.email")
    @Mapping(target = "total", expression = "java(calculateTotal(order))")
    @Mapping(target = "subTotal", expression = "java(calculateSubTotal(order))")
    OrderResponse toResponse(Order order);

//    @Mapping(target = "productId", source = "product.id")
//    @Mapping(target = "productName", source = "product.name")
//    @Mapping(target = "thumbnail", source = "product.thumbnail")
//    @Mapping(target = "lineTotal", expression = "java(orderLine.getUnitPrice().multiply(java.math.BigDecimal.valueOf(orderLine.getQty())))")
//    OrderItemResponse toOrderItemResponse(Order order);

//    ----------------------------------------
    default BigDecimal calculateSubTotal(Order order) {
        if (order.getItems() == null)
            return BigDecimal.ZERO;

        return order.getItems().stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQty())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    default BigDecimal calculateTotal(Order order) {
        BigDecimal discount = order.getDiscount() == null ? BigDecimal.ZERO : order.getDiscount();
        return calculateSubTotal(order).subtract(discount);
    }
//    ----------------------------------------

    Order toEntity(CreateOrderRequest request);
}
