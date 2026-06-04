package model.dao.exception;

import exception.ApplicationException;
import utils.ErrorsMessages;

public class DaoException extends ApplicationException {

    public DaoException(){
        super(ErrorsMessages.DAO_ERROR);
    }

    public DaoException(Exception cause) {
        super(ErrorsMessages.DAO_ERROR, cause);
    }
}
