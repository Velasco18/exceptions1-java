package model.services;

import java.time.LocalDate;

import model.entities.Contract;
import model.entities.Installment;

public class ContractService {
	
	private OnlinePaymentService onlinePaymentService;
	
	

	public ContractService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}
	
	
	public void processContract(Contract contract, int months) {
		//Pada ter a quantidade de parcelas preciso criar um for que vai contabilizar 
		//Qual vai ser a data de vencimento de cada parcelas?
		//Vai serr a data original do contrato, somada a quantidade de meses da variavel i
		
		double basicQuota = contract.getTotalValue() / months; // para calcular o  valor de cada parcela
		
		for(int i = 1; i <= months; i++) {
			LocalDate dueDate = contract.getDate().plusMonths(i);
			
			double interest = onlinePaymentService.interest(basicQuota, i);
			double fee = onlinePaymentService.paymenteFee(basicQuota + interest);
			double quota = basicQuota + interest + fee;
			
			contract.getInstalments().add(new Installment(dueDate, quota));
			
			
			
		}
			
		
	}
	
	

}
