package com.jet.tts

/**
 * Keeps caller IDs and internal requests in disjoint engine namespaces. Prefixing every caller
 * ID is reversible, including IDs that already contain the prefix or equal [WARM_UP].
 */
internal object EngineUtteranceIds {
    const val WARM_UP: String = "com.jet.tts.internal:warm-up"
    private const val CALLER_PREFIX: String = "com.jet.tts.caller:"

    fun encode(id: String): String = CALLER_PREFIX + id

    fun decode(id: String): String = id.removePrefix(prefix = CALLER_PREFIX)
}
