package model.exceptions;

//Essas classe de exceção ela pode ser uma extensão da classe EXCEPTION OU DA RUNTIMEEXCEPTION
//a diferencia entre elas é que a classe Runtimeexception o compilador não obriga a tatar diferente da classe Exception
public class DomainException extends RuntimeException {

	/** classes serializable os objetos podem seer convertidos para bits e podem trafegar em redes
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DomainException(String msg) {
		super(msg);
	}
	

}
