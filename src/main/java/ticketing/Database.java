package ticketing;

import java.util.logging.Logger;
import java.util.logging.Level;

public class Database {
    private static final Logger LOGGER = Logger.getLogger(Database.class.getName());

    public void connect() {
        LOGGER.log(Level.INFO, "Connecting database...");
    }

    public void save(Ticket ticket) {
        LOGGER.log(Level.INFO, "Saving ticket: {0}", ticket.getTotal());
    }
}
