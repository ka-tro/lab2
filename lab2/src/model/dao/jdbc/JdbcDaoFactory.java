package model.dao.jdbc;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import model.dao.BookDao;
import model.dao.DaoConnection;
import model.dao.DaoFactory;
import model.dao.ReaderDao;

import javax.sql.DataSource;
import java.sql.Connection;

public class JdbcDaoFactory extends DaoFactory {

    private final DataSource dataSource;

    public JdbcDaoFactory() {
        try {
            HikariConfig config = new HikariConfig();
            config.setDriverClassName("org.postgresql.Driver");
            config.setJdbcUrl("jdbc:postgresql://localhost:5432/postgres");
            config.setUsername("postgres");
            config.setPassword("30082007");
            config.setMaximumPoolSize(10);
            this.dataSource = new HikariDataSource(config);
        } catch (Exception e) {
            throw new RuntimeException("Помилка підключення HikariCP", e);
        }
    }

    @Override
    public DaoConnection getConnection() {
        try {
            return new JdbcDaoConnection(dataSource.getConnection());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public BookDao createBookDao(DaoConnection daoConnection) {
        JdbcDaoConnection jdbcConnection = (JdbcDaoConnection) daoConnection;
        Connection sqlConnection = jdbcConnection.getConnection();
        return new JdbcBookDao(sqlConnection);
    }

    @Override
    public ReaderDao createReaderDao(DaoConnection daoConnection) {
        JdbcDaoConnection jdbcConnection = (JdbcDaoConnection) daoConnection;
        Connection sqlConnection = jdbcConnection.getConnection();
        return new JdbcReaderDao(sqlConnection);
    }
}