package com.promptcut.app

import org.junit.Assert.assertTrue
import org.junit.Test

class ArSignageProfileTest {
    @Test fun profileRequiresAuthenticSourceFootageAndNaturalColours() {
        val brief = ArSignageProfile.instructions.lowercase()
        assertTrue(brief.contains("never invent or generate footage"))
        assertTrue(brief.contains("never replace, redraw, reconstruct, retouch"))
        assertTrue(brief.contains("preserve the true colours"))
        assertTrue(brief.contains("never pad with weak or repeated shots"))
    }

    @Test fun openingBrandTitleIsExact() {
        assertTrue(ArSignageProfile.OPENING_TITLE == "AR SIGNAGE")
    }
}
