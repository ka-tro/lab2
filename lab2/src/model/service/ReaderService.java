package model.service;

import model.dao.DaoConnection;
import model.dao.DaoFactory;
import model.dao.ReaderDao;
import model.entity.Reader;
import model.service.exception.ServiceException;
import utils.ErrorsMessages;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class ReaderService {
    private final DaoFactory daoFactory = DaoFactory.getInstance();

    public static final String SERVICE_ERROR_READER_EXIST =
            "Reader with this email ('%s') already exists";

    private static class Holder {
        static final ReaderService INSTANCE = new ReaderService();
    }

    public static ReaderService getInstance() {
        return Holder.INSTANCE;
    }

    public void create(Reader reader) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            ReaderDao dao = daoFactory.createReaderDao(connection);
            connection.begin();

            Optional<Reader> existingReader = dao.findByEmail(reader.getEmail());
            checkIfReaderAlreadyExist(existingReader);

            dao.create(reader);
            connection.commit();
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException("Error while creating reader", e);
        }
    }

    public void update(Reader reader) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            ReaderDao dao = daoFactory.createReaderDao(connection);
            connection.begin();

            Optional<Reader> existingReader = dao.findByEmail(reader.getEmail());
            existingReader.ifPresent(existing -> {
                if (!Objects.equals(reader.getId(), existing.getId())) {
                    checkIfReaderAlreadyExist(existingReader);
                }
            });

            dao.update(reader);
            connection.commit();
        } catch (Exception e) {
            throw new ServiceException("Error while updating reader", e);
        }
    }

    public void delete(int readerId) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            ReaderDao dao = daoFactory.createReaderDao(connection);
            dao.delete(readerId);
        } catch (Exception e) {
            throw new ServiceException("Error while deleting reader", e);
        }
    }

    public Optional<Reader> getById(Integer id) {
        try (DaoConnection connection = daoFactory.getConnection()) {
            ReaderDao dao = daoFactory.createReaderDao(connection);
            return dao.find(id);
        } catch (Exception e) {
            throw new ServiceException("Error while finding reader by id", e);
        }
    }

    public List<Reader> getAll() {
        try (DaoConnection connection = daoFactory.getConnection()) {
            ReaderDao readerDao = daoFactory.createReaderDao(connection);
            return readerDao.findAll();
        } catch (Exception e) {
            throw new ServiceException("Error while getting all readers", e);
        }
    }

    private void checkIfReaderAlreadyExist(Optional<Reader> existingReader) {
        if (existingReader.isPresent()) {
            throw new ServiceException("Reader already exists");
        }
    }
}