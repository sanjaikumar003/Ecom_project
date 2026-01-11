package project.Ecom.project.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.Ecom.project.entity.Order;

import java.util.Optional;

public interface OrderRepository extends JpaRepository <Order,Long>{
    Optional<Order> findByOrderNo(String orderNo);


}