package controller.validator;

import utils.AttributesHolder;
import utils.ErrorsMessages;

import java.util.regex.Pattern;

public class EmailValidator implements Validator<String> {
    private final Pattern emailPattern;

    public EmailValidator() {
        emailPattern = Pattern.compile(RegExp.EMAIL);
    }

    public EmailValidator(String emailRegex) {
        emailPattern = Pattern.compile(emailRegex);
    }

    @Override
    public boolean validate(String email, Errors errors) {
        if (!validate(email)) {
            errors.setResult(false);
            errors.addMessage(AttributesHolder.EMAIL, ErrorsMessages.EMAIL_INVALID);
            return errors.getResult();
        }
        return true;
    }

    @Override
    public boolean validate(String email) {
        return emailPattern.matcher(email).matches();
    }
}
