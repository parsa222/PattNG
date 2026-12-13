package com.v2ray.ang.ui.main

import com.v2ray.ang.ui.mobile.main.decoy222NeedsRestart
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class Decoy222NeedsRestartTest {
    @Test
    fun switchingTheSettingOnOrOffNeedsARestart() {
        assertTrue(decoy222NeedsRestart(false, "chatgpt.com", true, "chatgpt.com"))
        assertTrue(decoy222NeedsRestart(true, "chatgpt.com", false, "chatgpt.com"))
    }

    @Test
    fun aNewDecoyNeedsARestartOnlyWhileTheSettingIsOn() {
        assertTrue(decoy222NeedsRestart(true, "chatgpt.com", true, "hcaptcha.com"))
        // Off before and after: the decoy is not used, so changing it changes nothing the core runs with.
        assertFalse(decoy222NeedsRestart(false, "chatgpt.com", false, "hcaptcha.com"))
    }

    @Test
    fun savingWhatIsStoredNeedsNoRestart() {
        assertFalse(decoy222NeedsRestart(true, "chatgpt.com", true, "chatgpt.com"))
        assertFalse(decoy222NeedsRestart(false, "chatgpt.com", false, "chatgpt.com"))
    }
}
