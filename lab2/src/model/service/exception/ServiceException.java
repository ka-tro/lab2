package model.service.exception;

import exception.ApplicationException;
import utils.ErrorsMessages;

public class ServiceException extends ApplicationException {
    public ServiceException(){
        super(ErrorsMessages.SERVICE_ERROR);
    }

    public ServiceException(Exception cause) {
        super(ErrorsMessages.SERVICE_ERROR, cause);
    }

    public ServiceException(String messageKey) {
        super(messageKey);
    }
    public ServiceException(String messageKey, Exception cause) {
        super(messageKey, cause);
    }
    @Override
    public ServiceException addLogMessage(String logMessage) {
        super.addLogMessage(logMessage);
        return this;
    }
}
