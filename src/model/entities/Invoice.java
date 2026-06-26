package model.entities;

public class Invoice {
	
	private Double basicPayment;
	private Double tax;
	
	public Invoice() {
		
	}

	public Invoice(Double basicPayment, Double tax) {
		this.basicPayment = basicPayment;
		this.tax = tax;
	}

	public Double getBasicPayment() {
		return basicPayment;
	}

	public void setBasicPayment(Double basicPayment) {
		this.basicPayment = basicPayment;
	}

	public Double getTax() {
		return tax;
	}

	public void setTax(Double tax) {
		this.tax = tax;
	}
	
	//é um atributo, mas é um atributo calculando os outros dois, pegamos os get porque se fizermos uma alteraçao nos metodos ele já vai ter a mesma egra
	public Double getTotalPayment() {
		return getBasicPayment() + getTax();
	}
	
	
	

}
