package controller.validator;

import model.entity.Reader;
import utils.AttributesHolder;
import utils.ErrorsMessages;

import java.util.regex.Pattern;

public class ReaderValidator implements Validator<Reader> {
    private final EmailValidator emailValidator;
    private final Pattern namePattern;

    public ReaderValidator() {
        emailValidator = new EmailValidator();
        namePattern = Pattern.compile(RegExp.NAME);
    }

    @Override
    public boolean validate(Reader reader, Errors errors) {
        if (reader != null) {
            if (!namePattern.matcher(reader.getName()).matches()) {
                reject(errors, AttributesHolder.FIRST_NAME, ErrorsMessages.NAME_INVALID);
            }
            if (!namePattern.matcher(reader.getSurname()).matches()) {
                reject(errors, AttributesHolder.LAST_NAME, ErrorsMessages.SURNAME_INVALID);
            }
            if (reader.getPhone() == null || reader.getPhone().isEmpty()) {
                reject(errors, AttributesHolder.PHONE, ErrorsMessages.PHONE_INVALID);
            }
            emailValidator.validate(reader.getEmail(), errors);
        } else {
            reject(errors, AttributesHolder.READER, ErrorsMessages.INVALID);
        }
        return !errors.hasError();
    }

    @Override
    public boolean validate(Reader reader) {
        if (reader == null) return false;

        return namePattern.matcher(reader.getName()).matches() &&
                namePattern.matcher(reader.getSurname()).matches() &&
                reader.getPhone() != null && !reader.getPhone().isEmpty() &&
                emailValidator.validate(reader.getEmail());
    }

    private void reject(Errors errors, String attribute, String message){
        errors.addMessage(attribute, message);
        errors.setResult(false);
    }
}