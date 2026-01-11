package project.Ecom.project.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Entity
@Data
@NoArgsConstructor
@Table(name="orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
   @OneToMany (cascade=CascadeType.ALL,orphanRemoval = true)
   @JoinColumn(name = "order_id")
   @JsonManagedReference
    private List<OrderItem> orderItem;
    private Double totalItemAmount;
    private Double taxAmount;
    private String status;
    @Column(name = "order_no", nullable = false, unique = true)
    private String orderNo;


}
