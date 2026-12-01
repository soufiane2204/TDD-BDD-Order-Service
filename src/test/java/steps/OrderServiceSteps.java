package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import order.EmailService;
import order.Order;
import order.OrderRepository;
import order.OrderService;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class OrderServiceSteps {

    private final OrderRepository orderRepository = mock(OrderRepository.class);
    private final EmailService emailService = mock(EmailService.class);
    private final OrderService orderService = new OrderService(orderRepository, emailService);

    private Order order;
    private Exception error;

    private double viewedAmount;


    @Given("a registered customer")
    public void aRegisteredCustomer() {
    }

    @Given("an order with an amount of {double}")
    public void anOrderWithAnAmountOf(double amount) {
        order = new Order(1L, amount);
    }


    @When("the customer places the order")
    public void theCustomerPlacesTheOrder() {
        try {
            orderService.placeOrder(order);
        } catch (IllegalArgumentException e) {
            error = e;
        }
    }


    @Then("the order is recorded")
    public void theOrderIsRecorded() {
        assertNull(error, "The order should have been accepted");
        verify(orderRepository).save(order);
    }

    @Then("a confirmation email is sent to the customer")
    public void aConfirmationEmailIsSent() {
        verify(emailService).sendConfirmation(order);
    }


    @Then("the order is rejected")
    public void theOrderIsRejected() {
        assertNotNull(error, "The order should have been rejected");
    }

    @Then("the order is not recorded")
    public void theOrderIsNotRecorded() {
        verify(orderRepository, never()).save(any());
    }

    @Then("no confirmation email is sent")
    public void noConfirmationEmailIsSent() {
        verifyNoInteractions(emailService);
    }


    // --------------- view order -----------------------------




    @Given("there is an order number {long} with an amount of {double}")
    public void thereIsAnOrder(long id, double amount) {
        when(orderRepository.findById(id)).thenReturn(Optional.of(new Order(id, amount)));
    }

    @Given("there is no order number {long}")
    public void thereIsNoOrder(long id) {
        when(orderRepository.findById(id)).thenReturn(Optional.empty());
    }

    @When("the customer views the amount of order {long}")
    public void theCustomerViewsTheAmountOfOrder(long id) {
        try {
            viewedAmount = orderService.getOrderAmount(id);
        } catch (IllegalArgumentException e) {
            error = e;
        }
    }

    @Then("the customer sees an amount of {double}")
    public void theCustomerSeesAnAmountOf(double expected) {
        assertNull(error, "The order should have been found");
        assertEquals(expected, viewedAmount);
    }

    @Then("the order is not found")
    public void theOrderIsNotFound() {
        assertNotNull(error, "The order should not have been found");
    }
}