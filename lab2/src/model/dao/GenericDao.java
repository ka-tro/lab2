package model.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface GenericDao<E> {
    Optional<E> find(Integer id) throws SQLException;
    List<E> findAll() throws SQLException;
    void create(E entity) throws Exception;
    void update(E entity) throws SQLException;
    void delete(Integer id) throws SQLException;
}
