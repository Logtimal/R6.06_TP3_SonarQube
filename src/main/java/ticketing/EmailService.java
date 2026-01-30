package ticketing;

import java.util.logging.Logger;
import java.util.logging.Level;

public class EmailService {
    private static final Logger LOGGER = Logger.getLogger(EmailService.class.getName());

    public void send(String email) {
        LOGGER.log(Level.INFO, "Email sent to {0}", email);
    }
}
