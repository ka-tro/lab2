package controller.command;

import controller.FrontController;
import controller.validator.Errors;
import controller.validator.ReaderValidator; // Якщо у тебе є ReaderValidator, краще використати його
import controller.validator.Validator;
import model.entity.Book;
import model.entity.Reader;
import model.service.BookService;
import model.service.ReaderService;
import model.service.exception.ServiceException;
import utils.AttributesHolder;
import utils.PagesHolder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.PathsHolder;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class EditReader implements Command {
    private final BookService bookService = BookService.getInstance();
    private final ReaderService readerService = ReaderService.getInstance();
    private final Validator<Reader> readerValidator = new ReaderValidator();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException {
        Reader reader = buildReader(request);
        Errors errors = new Errors();
        if (readerValidator.validate(reader, errors)) {
            try {
                readerService.update(reader);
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
            String idParam = request.getParameter(AttributesHolder.ID);
            if (idParam != null && !idParam.isEmpty()) {
                reader.setId(Integer.parseInt(idParam));
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        reader.setName(request.getParameter(AttributesHolder.FIRST_NAME));
        reader.setSurname(request.getParameter(AttributesHolder.LAST_NAME));
        reader.setEmail(request.getParameter(AttributesHolder.EMAIL));
        reader.setPhone(request.getParameter(AttributesHolder.PHONE));
        String birthdayStr = request.getParameter(AttributesHolder.BIRTHDAY_DATE);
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