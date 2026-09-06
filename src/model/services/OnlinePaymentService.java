package model.services;

public interface OnlinePaymentService {
	
	double paymenteFee(double amount); //taxa de pagamento serecebndo como argumento um amount
	double interest(double amount, int months);

}
