package ticketing;

import java.util.logging.Level;
import java.util.logging.Logger;

public class PaymentService {
	
	private static final Logger LOGGER =
	        Logger.getLogger(PaymentService.class.getName());

    public boolean pay(double amount) {
    	LOGGER.log(Level.INFO,"Paying {0} €", amount);
        return true;
    }
}
