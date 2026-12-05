package com.jet.tts

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class EngineUtteranceIdsTest {
    @Test
    fun caller_ids_cannot_be_mistaken_for_warm_up() {
        val ids = listOf("", "greeting", "com.jet.tts.WARM_UP", EngineUtteranceIds.WARM_UP,
            "com.jet.tts.caller:" + EngineUtteranceIds.WARM_UP)

        ids.forEach { id ->
            val engineId = EngineUtteranceIds.encode(id)
            assertNotEquals(EngineUtteranceIds.WARM_UP, engineId)
            assertEquals(id, EngineUtteranceIds.decode(engineId))
        }
        assertEquals(ids.size, ids.map(EngineUtteranceIds::encode).distinct().size)
    }
}
