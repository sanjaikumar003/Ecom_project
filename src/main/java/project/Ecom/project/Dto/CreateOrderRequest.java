package project.Ecom.project.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
public class CreateOrderRequest {
    private List<OrderItemDto> orderItems;
}
