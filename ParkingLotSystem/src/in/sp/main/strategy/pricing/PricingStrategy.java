package in.sp.main.strategy.pricing;

import in.sp.main.model.Ticket;

public interface PricingStrategy {
    double calculatePrice(Ticket ticket);
}
