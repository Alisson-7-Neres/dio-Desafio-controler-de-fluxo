package br.com.desafio;

public class ParametrosInvalidosException extends Exception {

	private static final long serialVersionUID = -2976699653318110918L;
	
	private String detailMessage;;
	
	@Override
	public String getMessage () {
		detailMessage = "O segundo parâmetro deve ser maior que o primeiro";
		return detailMessage;
	}

}
