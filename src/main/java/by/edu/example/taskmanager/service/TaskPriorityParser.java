package by.edu.example.taskmanager.service;

import java.util.Locale;
import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component; // <-- ДОБАВЛЕН ИМПОРТ

/**
 * Парсер приоритета задачи.
 */
@Component // <-- ДОБАВЛЕНА АННОТАЦИЯ
public class TaskPriorityParser {

    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }

        String cleanValue = rawValue.trim();

        try {
            return TaskPriority.valueOf(cleanValue.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException cause) {
            throw new InvalidTaskPriorityException(rawValue, cause);
        }

    }
}
