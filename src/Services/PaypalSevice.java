package src.Services;

public class PaypalSevice implements OnlinePaymentService{
    
    public double paymentFree(double amount){
        return amount * 0.02;
    }

    public double interest(double amount, int months){
        return amount * 0.01 * months;
    }
}
