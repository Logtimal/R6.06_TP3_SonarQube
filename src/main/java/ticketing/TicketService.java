package ticketing;

import java.util.logging.Logger;
import java.util.logging.Level;

public class TicketService {
    
    private static final Logger LOGGER = Logger.getLogger(TicketService.class.getName());
    private static final double VIP_DISCOUNT = 10;
    private static final double STANDARD_DISCOUNT = 5;

    private final Database database = new Database();
    private final EmailService emailService = new EmailService();
    private final PaymentService paymentService = new PaymentService();


    public double buyTicket(TicketRequest request) {
        LOGGER.log(Level.INFO, "Buying ticket...");

        if (!isRequestValid(request)) {
            return 0;
        }

        double total = calculateTotal(request);
        processPayment(total, request);

        if (request.getEmail() != null && request.getEmail().length() > 5) {
            LOGGER.log(Level.INFO, "Email ok");
        }

        return total;
    }

    private boolean isRequestValid(TicketRequest request) {
        if (request == null) {
            LOGGER.log(Level.WARNING, "Request is null");
            return false;
        }

        if (request.getEvent() == null) {
            LOGGER.log(Level.WARNING, "Event null");
            return false;
        }

        if (request.getQuantity() <= 0) {
            LOGGER.log(Level.WARNING, "Quantity invalid");
            return false;
        }

        if (request.getEvent().getAvailableSeats() < request.getQuantity()) {
            LOGGER.log(Level.WARNING, "Not enough seats");
            return false;
        }

        return true;
    }

    private double calculateTotal(TicketRequest request) {
        double basePrice = calculateBasePrice(request.getEvent(), request.getQuantity());
        double discountedPrice = applyDiscounts(basePrice, request);
        double seasonalPrice = applySeasonalMultiplier(discountedPrice, request.getSeason());
        return Math.max(0, seasonalPrice);
    }

    private double calculateBasePrice(Event event, int quantity) {
        double multiplier = switch (event.getType()) {
            case SPORT -> 1.1;
            case CONF -> 0.8;
            default -> 1.0;
        };
        return event.getPrice() * quantity * multiplier;
    }

    private double applyDiscounts(double price, TicketRequest request) {
        double discounted = price;

        if (request.isVip()) {
            discounted -= VIP_DISCOUNT;
        }

        int standardCount = 0;
        if (request.isNewsletter()) standardCount++;
        if (request.isStudent()) standardCount++;
        if (request.isSenior()) standardCount++;
        if (request.isEmployee()) standardCount++;
        if (request.isPromo()) standardCount++;

        discounted -= STANDARD_DISCOUNT * standardCount;

        return discounted;
    }

    private double applySeasonalMultiplier(double price, String season) {
        if (season == null) {
            return price;
        }

        double multiplier = switch (season) {
            case "SUMMER" -> 1.2;
            case "WINTER" -> 0.9;
            case "SPRING" -> 1.1;
            default -> 1.0;
        };

        return price * multiplier;
    }

    private void processPayment(double total, TicketRequest request) {
        try {
            paymentService.pay(total);
            database.connect();
            database.save(new Ticket(total));
            emailService.send(request.getEmail());
            request.getEvent().removeSeats(request.getQuantity());
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Payment processing failed", ex);
        }
    }
}
