package project.Ecom.project.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.Ecom.project.Dto.CreateOrderRequest;
import project.Ecom.project.Dto.OrderCreatedDto;
import project.Ecom.project.Dto.OrderItemDto;
import project.Ecom.project.Repository.EcomRepository;
import project.Ecom.project.Repository.OrderRepository;
import project.Ecom.project.entity.Ecom;
import project.Ecom.project.entity.Order;
import project.Ecom.project.entity.OrderItem;

import java.util.ArrayList;

@Service
public class OrderService {
    @Autowired
    private EcomRepository repo;
    @Autowired
    private OrderRepository orderRepo;
    public OrderCreatedDto createOrder(CreateOrderRequest orderRequest) {

        Order order = new Order();
        order.setStatus("PENDING");
        order.setOrderItem(new ArrayList<>());

        double totalItemAmount = 0;

        for (OrderItemDto item : orderRequest.getOrderItems()) {

            OrderItem orderItem = new OrderItem();
            orderItem.setName(item.getName());
            orderItem.setImage(item.getImage());
            orderItem.setPrice(item.getPrice());

            Ecom ecom = repo.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Item Not Found"));

            orderItem.setProduct(ecom);


            totalItemAmount += item.getPrice();
            order.getOrderItem().add(orderItem);
        }

        double taxAmount = 10;

        order.setTotalItemAmount(totalItemAmount);
        order.setTaxAmount(taxAmount);
        order.setOrderNo("ORD-" + System.currentTimeMillis());
        Order savedOrder = orderRepo.save(order);
        return new OrderCreatedDto(savedOrder.getOrderNo());

    }
    public Order getOrder(String orderId){
        return orderRepo.findByOrderNo(orderId).orElseThrow(() -> new RuntimeException("Order Not Found"));
    }
}
