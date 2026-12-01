import order.EmailService;
import order.Order;
import order.OrderRepository;
import order.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;
    @Mock
    private EmailService emailService;
    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldSaveOrder_whenOrderIsValid(){
        Order order = new Order(1L,25.00);

        orderService.placeOrder(order);

        verify(orderRepository).save(order);

    }
    @Test
    void shouldSendConfirmation_whenOrderIsValid(){
        Order order = new Order(1L,25.00);

        orderService.placeOrder(order);

        verify(emailService).sendConfirmation(order);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-25.00, 0.0})
    void shouldRejectOrder_whenAmountIsNotPositive(double amount){
        Order order = new Order(1L,amount);

        assertThrows(IllegalArgumentException.class, () -> orderService.placeOrder(order));

        verify(orderRepository, never()).save(any());
        verifyNoInteractions(emailService);


    }

    @Test
    void shouldReturnAmount_whenOrderExists() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(new Order(1L, 25.0)));

        double amount = orderService.getOrderAmount(1L);

        assertEquals(25.0, amount);
    }
    @Test
    void shouldThrowException_whenOrderDoesNotExist() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> orderService.getOrderAmount(99L));
    }
}
