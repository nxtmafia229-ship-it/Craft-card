package com.invitecraft.core

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InvitationTitleValidatorTest {
    @Test
    fun rejectsBlankTitles() {
        assertFalse(InvitationTitleValidator.isValid("   "))
    }

    @Test
    fun acceptsHindiAndEnglishTitles() {
        assertTrue(InvitationTitleValidator.isValid("शादी समारोह"))
        assertTrue(InvitationTitleValidator.isValid("Birthday Party"))
    }

    @Test
    fun rejectsTitlesLongerThanSixtyCharacters() {
        assertFalse(InvitationTitleValidator.isValid("a".repeat(61)))
    }
}
