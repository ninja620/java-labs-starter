package edu.course.lab07;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class DataAnalytics {
    private DataAnalytics() {
    }
    public static List<ProjectTask> filterByStatus(
            List<ProjectTask> tasks, String status) {
        return tasks.stream()
                .filter(task -> task.getStatus().equals(status))
                .toList();
    }
    public static List<String> normalizedCategories(
            List<ProjectTask> tasks) {
        return tasks.stream()
                .map(ProjectTask::getCategory)
                .map(text -> text.strip().toLowerCase(Locale.ROOT))
                .sorted()
                .toList();
    }
    public static Map<String, Long> countByCategory(
            List<ProjectTask> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(
                        ProjectTask::getCategory,
                        LinkedHashMap::new,
                        Collectors.counting()));
    }
    public static Optional<ProjectTask> maxByEffort(
            List<ProjectTask> tasks) {
        return tasks.stream()
                .max(Comparator.comparingInt(ProjectTask::getEffortHours));
    }
    public static List<ProjectTask> sortByEffortAndTitle(
            List<ProjectTask> tasks) {
        Comparator<ProjectTask> byEffortThenTitle =
                Comparator.comparingInt(ProjectTask::getEffortHours)
                        .thenComparing(ProjectTask::getTitle);

        return tasks.stream()
                .sorted(byEffortThenTitle)
                .toList();
    }
}

