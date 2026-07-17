package co.istad.productapisimpledemo.repository;

import co.istad.productapisimpledemo.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
