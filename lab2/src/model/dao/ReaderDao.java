package model.dao;

import model.entity.Reader;
import java.util.Optional;

public interface ReaderDao extends GenericDao<Reader> {
    Optional<Reader> findByEmail(String email);
}