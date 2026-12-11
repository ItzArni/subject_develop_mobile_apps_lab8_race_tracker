package com.example.racetracker

import com.example.racetracker.ui.RaceParticipant
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.*
import kotlinx.coroutines.ExperimentalCoroutinesApi
import org.junit.Test
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class RaceParticipantTest {
    private fun player(increment: Int = 1) = RaceParticipant("Test", progressIncrement = increment)

    @Test fun raceParticipant_RaceStarted_ProgressUpdated() = runTest {
        val racer = player()
        val job = launch { racer.run() }
        advanceTimeBy(racer.progressDelayMillis)
        runCurrent()
        assertEquals(1, racer.currentProgress)
        job.cancel()
    }

    @Test fun raceParticipant_RaceFinished_ProgressUpdated() = runTest {
        val racer = player()
        launch { racer.run() }
        advanceUntilIdle()
        assertEquals(100, racer.currentProgress)
    }

    @Test fun cancellationPausesAndResumeContinues() = runTest {
        val racer = player()
        val job = launch { racer.run() }
        advanceTimeBy(1500); runCurrent()
        job.cancel(); runCurrent()
        val paused = racer.currentProgress
        advanceTimeBy(5000); runCurrent()
        assertEquals(paused, racer.currentProgress)
        launch { racer.run() }; advanceUntilIdle()
        assertEquals(100, racer.currentProgress)
        racer.reset(); assertEquals(0, racer.currentProgress)
    }

    @Test fun bothParticipantsRunConcurrently() = runTest {
        val one = player(); val two = player(2)
        val a = launch { one.run() }; val b = launch { two.run() }
        advanceTimeBy(500); runCurrent()
        assertEquals(1, one.currentProgress)
        assertEquals(2, two.currentProgress)
        a.cancel(); b.cancel()
    }

    @Test fun progressCannotExceedFinish() = runTest {
        val racer = player(3); racer.run()
        assertEquals(100, racer.currentProgress)
    }
}
