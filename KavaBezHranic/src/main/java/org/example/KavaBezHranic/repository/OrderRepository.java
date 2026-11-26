package org.example.KavaBezHranic.repository;

import org.example.KavaBezHranic.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
