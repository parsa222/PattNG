package com.v2ray.ang.ui.main

import com.v2ray.ang.ui.mobile.main.mirageSniNeedsRestart
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MirageSniNeedsRestartTest {
    @Test
    fun switchingTheSettingOnOrOffNeedsARestart() {
        assertTrue(mirageSniNeedsRestart(false, "chatgpt.com", true, "chatgpt.com"))
        assertTrue(mirageSniNeedsRestart(true, "chatgpt.com", false, "chatgpt.com"))
    }

    @Test
    fun aNewDecoyNeedsARestartOnlyWhileTheSettingIsOn() {
        assertTrue(mirageSniNeedsRestart(true, "chatgpt.com", true, "hcaptcha.com"))
        // Off before and after: the decoy is not used, so changing it changes nothing the core runs with.
        assertFalse(mirageSniNeedsRestart(false, "chatgpt.com", false, "hcaptcha.com"))
    }

    @Test
    fun savingWhatIsStoredNeedsNoRestart() {
        assertFalse(mirageSniNeedsRestart(true, "chatgpt.com", true, "chatgpt.com"))
        assertFalse(mirageSniNeedsRestart(false, "chatgpt.com", false, "chatgpt.com"))
    }
}
