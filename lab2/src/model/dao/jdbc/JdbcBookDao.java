package model.dao.jdbc;

import model.dao.BookDao;
import model.entity.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcBookDao extends AbstractJdbcDao<Book> implements BookDao {

    private static final String SELECT_ALL = "SELECT * FROM book";
    private static final String SELECT_BY_ID = "SELECT * FROM book WHERE id = ?";
    private static final String INSERT = "INSERT INTO book (name, author, publishing_house, pages, year_publishing) VALUES (?, ?, ?, ?, ?)";
    private static final String UPDATE = "UPDATE book SET name = ?, author = ?, publishing_house = ?, pages = ?, year_publishing = ? WHERE id = ?";
    private static final String DELETE = "DELETE FROM book WHERE id = ?";

    public JdbcBookDao(Connection connection) {
        super(connection);
    }

    @Override
    protected String getSelectAllQuery() { return SELECT_ALL; }
    @Override
    protected String getSelectByIdQuery() { return SELECT_BY_ID; }
    @Override
    protected String getCreateQuery() { return INSERT; }
    @Override
    protected String getUpdateQuery() { return UPDATE; }
    @Override
    protected String getDeleteQuery() { return DELETE; }

    @Override
    protected Book getEntityFromResultSet(ResultSet rs) throws SQLException {
        return new Book(
                rs.getString("name"),
                rs.getInt("id"),
                rs.getString("author"),
                rs.getString("publishing_house"),
                rs.getInt("pages"),
                rs.getInt("year_publishing")
        );
    }

    @Override
    protected void prepareStatementForInsert(PreparedStatement query, Book entity) throws SQLException {
        query.setString(1, entity.getName());
        query.setString(2, entity.getAuthor());
        query.setString(3, entity.getPublishingHouse());
        query.setInt(4, entity.getPages());
        query.setInt(5, entity.getYearPublishing());
    }

    @Override
    protected void prepareStatementForUpdate(PreparedStatement query, Book entity) throws SQLException {
        prepareStatementForInsert(query, entity);
        query.setInt(6, entity.getId());
    }

    @Override
    protected void setIdForEntity(Book entity, int id) {
        entity.setId(id);
    }
}