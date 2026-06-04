package controller.command;

import controller.FrontController;
import controller.validator.Errors;
import controller.validator.ReaderValidator;
import controller.validator.Validator;
import model.entity.Reader;
import model.service.ReaderService;
import model.service.exception.ServiceException;
import utils.AttributesHolder;
import utils.PagesHolder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.PathsHolder;

import java.io.IOException;
import java.sql.SQLException;

public class AddReader implements Command {
    private final ReaderService readerService = ReaderService.getInstance();
    private final Validator<Reader> readerValidator = new ReaderValidator();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
        Reader reader = buildReader(request);
        Errors errors = new Errors();

        if (readerValidator.validate(reader, errors)) {
            try {
                readerService.create(reader);
                return FrontController.REDIRECT + PathsHolder.READERS;
            } catch (ServiceException e) {
                errors.addMessage("email", "Читач з таким email вже існує!");
                request.setAttribute(AttributesHolder.ERRORS, errors);
                request.setAttribute(AttributesHolder.READER, reader);
                return PagesHolder.READER;
            }
        }

        request.setAttribute(AttributesHolder.ERRORS, errors);
        request.setAttribute(AttributesHolder.READER, reader);
        return PagesHolder.READER;
    }

    private Reader buildReader(HttpServletRequest request) {
        Reader reader = new Reader();

        try {
            String idParam = request.getParameter("id");
            if (idParam != null && !idParam.isEmpty()) {
                reader.setId(Integer.parseInt(idParam));
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        reader.setName(request.getParameter("name"));
        reader.setSurname(request.getParameter("surname"));
        reader.setEmail(request.getParameter("email"));
        reader.setPhone(request.getParameter("phone"));
        String birthdayStr = request.getParameter("birthday_date");
        if (birthdayStr != null && !birthdayStr.isEmpty()) {
            try {
                reader.setBirthdayDate(java.sql.Date.valueOf(birthdayStr));
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }

        return reader;
    }
}