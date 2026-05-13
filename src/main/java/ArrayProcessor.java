import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Завдання 3: Інтеграція логування у проект з ЛР4
public class ArrayProcessor {
    
    // Створюємо логер для цього класу
    private static final Logger LOG = LogManager.getLogger(ArrayProcessor.class);

    public int findMax(int[] array) {
        LOG.info("Викликано метод findMax()");
        
        if (array == null || array.length == 0) {
            LOG.error("Критична помилка: передано порожній масив або null!");
            throw new IllegalArgumentException("Масив не може бути порожнім");
        }
        
        LOG.debug("Розмір переданого масиву: " + array.length);
        
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                LOG.debug("Знайдено нове максимальне значення: " + array[i] + " (попереднє: " + max + ")");
                max = array[i];
            }
        }
        
        LOG.info("Пошук успішно завершено. Максимальне значення: " + max);
        return max;
    }
}
