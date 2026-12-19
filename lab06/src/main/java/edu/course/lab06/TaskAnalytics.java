package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TaskAnalytics {
    // Сколько задач у каждого статуса
    public static Map<String, Integer> countByStatus(List<ProjectTask> tasks) {
        Map<String, Integer> counts = new LinkedHashMap<>(); // Для счетчиков
        for (ProjectTask task : tasks) { // По очериди взять задачу
            String status = task.getStatus();
            Integer current = counts.get(status);
            counts.put(status, (current == null) ? 1 : current + 1);
        }
        return counts;
    }
    // Какие уникальные категории встречаются
    public static Set<String> getUniqueCategories(List<ProjectTask> tasks) {
        Set<String> categories = new LinkedHashSet<>();
        for (ProjectTask task : tasks) {
            categories.add(task.getCategory());
        }
        return categories;
    }
    // В каком порядке расположить задачи
    public static List<ProjectTask> sortByEffortAndId(List<ProjectTask> tasks) {
        List<ProjectTask> copy = new ArrayList<>(tasks);
        copy.sort( // вызов метода сортировки списка copy
            Comparator.comparingInt(ProjectTask::getEffortHours)
                      .thenComparingInt(ProjectTask::getId)
        );
        return copy;
    }
}