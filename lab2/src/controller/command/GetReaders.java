package controller.command;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.entity.Reader;
import model.service.ReaderService;
import utils.PagesHolder;

import java.util.Comparator;
import java.util.List;

public class GetReaders implements Command {
    private final ReaderService readerService = ReaderService.getInstance();

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        List<Reader> readerList = readerService.getAll();
        String sortBy = request.getParameter("sortBy");
        if (sortBy != null) {
            switch (sortBy) {
                case "id":
                    readerList.sort(Comparator.comparing(Reader::getId));
                    break;
                case "name":
                    readerList.sort(Comparator.comparing(Reader::getName));
                    break;
                case "surname":
                    readerList.sort(Comparator.comparing(Reader::getSurname));
                    break;
                case "email":
                    readerList.sort(Comparator.comparing(Reader::getEmail));
                    break;
            }
        }
        request.setAttribute("readers", readerList);

        return PagesHolder.READERS;
    }
}