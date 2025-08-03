package exitpanel;

import parkingticket.ParkingTicket;
import payment.PaymentProcessor;

public class ExitPanel {

    private PaymentProcessor paymentProcessor;

    public ExitPanel() {
    }

    public ExitPanel(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public PaymentProcessor getPaymentProcessor() {
        return paymentProcessor;
    }

    public void setPaymentProcessor(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void unparkVehicle(ParkingTicket ticket){
        if(ticket == null || ticket.getParkingSpot() == null) {
            return;
        }
        long duration = (System.currentTimeMillis() - ticket.getEntryTime()) / 1000;
        double cost = 50 + duration * 0.1;
        ticket.getParkingSpot().unparkVehicle(ticket.getVehicle());

        paymentProcessor.processPayment(cost);
    }

}
