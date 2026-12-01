package order;

public class OrderService {

    private final  OrderRepository orderRepository;
    private final EmailService emailService;
    private static final  String INVALID_AMOUNT_MESSAGE = "order.Order amount must be positive: ";

    public OrderService(OrderRepository orderRepository, EmailService emailService) {
        this.orderRepository = orderRepository;
        this.emailService = emailService;
    }

    public void placeOrder(Order order){
        if (!isValidAmount(order)) {
            throw new IllegalArgumentException(INVALID_AMOUNT_MESSAGE + order.getAmount());

        }
        orderRepository.save(order);
        emailService.sendConfirmation(order);
    }

    public double getOrderAmount(Long id) {
        return orderRepository.findById(id)
                .map(Order::getAmount)
                .orElseThrow(() -> new IllegalArgumentException("order.Order not found: " + id));
    }

    private boolean isValidAmount(Order order){
        return order.getAmount() > 0;
    }
}
