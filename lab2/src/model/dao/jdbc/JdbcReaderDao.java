package model.dao.jdbc;

import model.dao.ReaderDao;
import model.entity.Reader;

import java.sql.*;
import java.util.Optional;

public class JdbcReaderDao extends AbstractJdbcDao<Reader> implements ReaderDao {

    private static final String SELECT_ALL = "SELECT * FROM reader";
    private static final String SELECT_BY_ID = "SELECT * FROM reader WHERE id = ?";
    private static final String INSERT = "INSERT INTO reader (name, surname, email, phone, birthday_date) VALUES (?, ?, ?, ?, ?)";
    private static final String UPDATE = "UPDATE reader SET name = ?, surname = ?, email = ?, phone = ?, birthday_date = ? WHERE id = ?";
    private static final String DELETE = "DELETE FROM reader WHERE id = ?";

    public JdbcReaderDao(Connection connection) {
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
    protected Reader getEntityFromResultSet(ResultSet rs) throws SQLException {
        return new Reader(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("surname"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getDate("birthday_date")
        );
    }

    @Override
    protected void prepareStatementForInsert(PreparedStatement query, Reader entity) throws SQLException {
        query.setString(1, entity.getName());
        query.setString(2, entity.getSurname());
        query.setString(3, entity.getEmail());
        query.setString(4, entity.getPhone());

        // Правильна робота з датою
        if (entity.getBirthdayDate() != null) {
            query.setDate(5, new java.sql.Date(entity.getBirthdayDate().getTime()));
        } else {
            query.setNull(5, java.sql.Types.DATE);
        }
    }

    @Override
    protected void prepareStatementForUpdate(PreparedStatement query, Reader entity) throws SQLException {
        prepareStatementForInsert(query, entity);
        query.setInt(6, entity.getId());
    }

    @Override
    protected void setIdForEntity(Reader entity, int id) {
        entity.setId(id);
    }

    @Override
    public Optional<Reader> findByEmail(String email) {
        Optional<Reader> result = Optional.empty();
        String sql = "SELECT * FROM reader WHERE email = ?";
        try (PreparedStatement query = connection.prepareStatement(sql)) {
            query.setString(1, email);
            ResultSet rs = query.executeQuery();
            if (rs.next()) {
                result = Optional.of(getEntityFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Помилка пошуку за email", e);
        }
        return result;
    }
}