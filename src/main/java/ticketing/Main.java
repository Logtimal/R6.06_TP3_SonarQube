package ticketing;

import java.util.logging.Logger;
import java.util.logging.Level;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        Event event = new Event(EventType.CONCERT, 100, 50);
        TicketService service = new TicketService();

        TicketRequest request = new TicketRequest.Builder()
                .event(event)
                .quantity(2)
                .vip(false)
                .newsletter(false)
                .student(true)
                .senior(false)
                .employee(false)
                .promo(false)
                .season("SUMMER")
                .email("user@mail.com")
                .build();

        double total = service.buyTicket(request);

        LOGGER.log(Level.INFO, "TOTAL = {0}", total);
    }
}
