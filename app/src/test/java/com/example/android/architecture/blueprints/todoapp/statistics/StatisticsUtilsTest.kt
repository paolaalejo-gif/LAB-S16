package com.example.android.architecture.blueprints.todoapp.statistics

import com.example.android.architecture.blueprints.todoapp.data.Task
import org.junit.Assert.assertEquals
import org.junit.Test

class StatisticsUtilsTest {

    @Test
    fun getActiveAndCompletedStats_noCompleted_returnsHundredZero() {
        val tasks = listOf(Task("title", "desc", isCompleted = false))
        val result = getActiveAndCompletedStats(tasks)
        assertEquals(100f, result.activeTasksPercent, 0.0f)
        assertEquals(0f, result.completedTasksPercent, 0.0f)
    }

    @Test
    fun getActiveAndCompletedStats_empty_returnsZeros() {
        val tasks = emptyList<Task>()
        val result = getActiveAndCompletedStats(tasks)
        assertEquals(0f, result.activeTasksPercent, 0.0f)
        assertEquals(0f, result.completedTasksPercent, 0.0f)
    }
}