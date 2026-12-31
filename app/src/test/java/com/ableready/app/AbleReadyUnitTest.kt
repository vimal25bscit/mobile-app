package com.ableready.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AbleReadyUnitTest {

    @Test
    fun disasterGuides_containsAllFourDisasters() {
        val titles = DisasterGuideProvider.getGuides().map { it.title }
        assertEquals(listOf("Floods", "Earthquakes", "Cyclones", "Fires"), titles)
    }

    @Test
    fun quizQuestions_allHaveValidCorrectIndex() {
        val questions = QuizProvider.getQuestions()
        assertTrue(questions.isNotEmpty())
        questions.forEach { q ->
            assertTrue(q.correctIndex in q.options.indices)
        }
    }

    @Test
    fun evacuationSteps_areNumberedSequentially() {
        val steps = EvacuationStepsProvider.getSteps()
        assertEquals(6, steps.size)
        steps.forEachIndexed { index, step ->
            assertEquals(index + 1, step.stepNumber)
        }
    }

    @Test
    fun sheltersAndSafetyTips_areNonEmpty() {
        assertTrue(ShelterProvider.getShelters().isNotEmpty())
        assertTrue(SafetyTipsProvider.getTips().isNotEmpty())
        assertTrue(DisabilitySafetyProvider.getGuidance().isNotEmpty())
    }
}
