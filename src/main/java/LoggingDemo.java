import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Демонстрація для Завдання 2 та 4
public class LoggingDemo {
    private static final Logger LOG = LogManager.getLogger(LoggingDemo.class);

    public static void main(String[] args) {
        System.out.println("=== Демонстрація роботи Log4j ===");
        LOG.debug("this is debug message");
        LOG.info("this is info message");
        LOG.warn("this is warn message");
        LOG.error("this is error message");
        LOG.fatal("this is fatal message");
        System.out.println("=================================");
        System.out.println("Перевірте файли logFile1.log та logFile2.log у корені проекту!");
    }
}
