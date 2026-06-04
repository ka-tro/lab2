package model.dao;

import java.io.InputStream;
import java.util.Properties;

public abstract class DaoFactory {

    public abstract DaoConnection getConnection();
    public abstract BookDao createBookDao(DaoConnection daoConnection);
    public abstract ReaderDao createReaderDao(DaoConnection daoConnection);
    public static final String DB_FILE = "/db.properties";
    private static final String DB_FACTORY_CLASS = "factory.class";
    private static DaoFactory instance;

    public static DaoFactory getInstance() {
        if (instance == null) {
            try {
                // Тимчасово спробуємо прочитати файл через інший шлях
                InputStream inputStream = DaoFactory.class.getClassLoader().getResourceAsStream("db.properties");
                if (inputStream == null) {
                    throw new RuntimeException("Файл db.properties не знайдено в classpath!");
                }
                Properties dbProps = new Properties();
                dbProps.load(inputStream);
                String factoryClass = dbProps.getProperty(DB_FACTORY_CLASS);
                instance = (DaoFactory) Class.forName(factoryClass).getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new RuntimeException("Помилка ініціалізації DaoFactory", e);
            }
        }
        return instance;
    }
}