package controller.command;

import controller.FrontController;
import model.service.ReaderService;
import utils.PathsHolder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DeleteReader implements Command {
    private final ReaderService readerService = ReaderService.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int readerId = Integer.parseInt(idParam);
                readerService.delete(readerId);
            } catch (NumberFormatException e) {
                System.out.println("Помилка парсингу ID при видаленні: " + idParam);
            }
        }
        return FrontController.REDIRECT + PathsHolder.READERS;
    }
}