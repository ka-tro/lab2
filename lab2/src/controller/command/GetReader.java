package controller.command;

import model.entity.Book;
import model.entity.Reader;
import model.service.BookService;
import model.service.ReaderService;
import utils.AttributesHolder;
import utils.PagesHolder;
import utils.PathsHolder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class GetReader implements Command {
    private final BookService bookService = BookService.getInstance();
    private final ReaderService readerService = ReaderService.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws SQLException {
        List<Book> bookList = bookService.getAll();
        request.setAttribute(AttributesHolder.BOOKS, bookList);
        String path = request.getRequestURI();
        if (path.contains(PathsHolder.EDIT_READER)) {

            String idParam = request.getParameter("id");

            if (idParam != null && !idParam.isEmpty()) {
                try {
                    int readerId = Integer.parseInt(idParam);
                    Optional<Reader> reader = readerService.getById(readerId);
                    reader.ifPresent(r -> request.setAttribute(AttributesHolder.READER, r));
                } catch (NumberFormatException e) {
                    System.out.println("Помилка парсингу ID: " + idParam);
                }
            }
        }
        if (request.getAttribute(AttributesHolder.READER) == null) {
            request.setAttribute(AttributesHolder.READER, new Reader());
        }
        return PagesHolder.READER;
    }
}