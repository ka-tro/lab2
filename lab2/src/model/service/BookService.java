package model.service;

import model.dao.BookDao;
import model.dao.DaoConnection;
import model.dao.DaoFactory;
import model.entity.Book;

import java.sql.SQLException;
import java.util.List;

public class BookService {
    private final DaoFactory daoFactory = DaoFactory.getInstance();

    private static class Holder{
        static final BookService INSTANCE = new BookService();
    }

    public static BookService getInstance(){
        return Holder.INSTANCE;
    }

    public List<Book> getAll() throws SQLException {
        try( DaoConnection connection = daoFactory.getConnection() ){
            BookDao countryDao = daoFactory.createBookDao(connection);
            return countryDao.findAll();
        }
    }
}
