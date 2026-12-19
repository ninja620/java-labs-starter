package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DataAnalyticsTest {
    private final ProjectTask api =
            new ProjectTask(10, "API", "OPEN", " Backend ", 8);
    private final ProjectTask ui =
            new ProjectTask(2, "UI", "DONE", "Frontend", 4);
    private final ProjectTask db =
            new ProjectTask(5, "DB", "OPEN", " Backend ", 4);
    private final ProjectTask qa =
            new ProjectTask(7, "Tests", "OPEN", "backend", 6);
    private final List<ProjectTask> tasks = List.of(api, ui, db, qa);
    @Test
    void returnsEmptyResultsForEmptyInput() {
        List<ProjectTask> empty = List.of();

        assertTrue(DataAnalytics.filterByStatus(empty, "OPEN").isEmpty());
        assertTrue(DataAnalytics.normalizedCategories(empty).isEmpty());
        assertTrue(DataAnalytics.countByCategory(empty).isEmpty());
        assertTrue(DataAnalytics.maxByEffort(empty).isEmpty());
        assertTrue(DataAnalytics.sortByEffortAndTitle(empty).isEmpty());
    }
    @Test
    void handlesOneTask() {
        List<ProjectTask> one = List.of(api);

        assertEquals(one, DataAnalytics.filterByStatus(one, "OPEN"));
        assertTrue(DataAnalytics.filterByStatus(one, "DONE").isEmpty());
        assertEquals(List.of("backend"),
                DataAnalytics.normalizedCategories(one));
        assertEquals(Map.of(" Backend ", 1L),
                DataAnalytics.countByCategory(one));
        assertEquals(Optional.of(api), DataAnalytics.maxByEffort(one));
        assertEquals(one, DataAnalytics.sortByEffortAndTitle(one));
    }
    @Test
    void filtersByStatusAndSortsNormalizedCategories() {
        assertEquals(List.of(api, db, qa),
                DataAnalytics.filterByStatus(tasks, "OPEN"));
        assertEquals(List.of("backend", "backend", "backend", "frontend"),
                DataAnalytics.normalizedCategories(tasks));
    }
    @Test
    void countsOriginalCategoriesInOrderOfAppearance() {
        Map<String, Long> result = DataAnalytics.countByCategory(tasks);

        assertEquals(Map.of(" Backend ", 2L, "Frontend", 1L, "backend", 1L),
                result);
        assertEquals(List.of(" Backend ", "Frontend", "backend"),
                new ArrayList<>(result.keySet()));
    }
    @Test
    void sortsByBothKeysAndFindsMaximum() {
        assertEquals(List.of(db, ui, qa, api),
                DataAnalytics.sortByEffortAndTitle(tasks));
        assertEquals(Optional.of(api), DataAnalytics.maxByEffort(tasks));
    }
    @Test
    void keepsMutableInputUnchanged() {
        List<ProjectTask> input = new ArrayList<>(tasks);
        List<ProjectTask> before = new ArrayList<>(input);

        DataAnalytics.filterByStatus(input, "OPEN");
        DataAnalytics.normalizedCategories(input);
        DataAnalytics.countByCategory(input);
        DataAnalytics.maxByEffort(input);
        DataAnalytics.sortByEffortAndTitle(input);

        assertEquals(before, input);
    }
}

