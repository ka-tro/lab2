package model.dao.jdbc;

import model.dao.DaoConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class JdbcDaoConnection implements DaoConnection {

    private final Connection connection;
    private boolean inTransaction = false;

    public JdbcDaoConnection(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void begin() {
        try {
            connection.setAutoCommit(false);
            inTransaction = true;
        } catch (SQLException e) {
            throw new RuntimeException("Помилка початку транзакції", e);
        }
    }

    @Override
    public void commit() {
        try {
            if (inTransaction) {
                connection.commit();
                inTransaction = false;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Помилка підтвердження транзакції", e);
        }
    }

    @Override
    public void rollback() {
        try {
            if (inTransaction) {
                connection.rollback();
                inTransaction = false;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Помилка відкоту транзакції", e);
        }
    }

    @Override
    public void close() {
        if (inTransaction) {
            rollback();
        }
        try {
            if (!connection.getAutoCommit()) {
                connection.setAutoCommit(true);
            }
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Помилка закриття з'єднання", e);
        }
    }

    Connection getConnection() {
        return connection;
    }
}