package guestbook.service;

public class InvalidPassowrdException extends ServiceException {

	private static final long serialVersionUID = 1L;

	public InvalidPassowrdException(String message) {
		super(message);
	}

}
