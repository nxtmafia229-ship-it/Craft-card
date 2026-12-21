package com.invitecraft.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InvitationTemplateCatalogTest {
    private val supportedOccasions = listOf(
        "Wedding", "Birthday", "Anniversary", "Festival",
        "Engagement", "Baby Shower", "Custom Event"
    )

    @Test
    fun providesMultipleTemplatesForEverySupportedOccasion() {
        supportedOccasions.forEach { occasion ->
            assertTrue(
                "Expected at least two templates for $occasion",
                InvitationTemplateCatalog.forOccasion(occasion).size >= 2
            )
        }
    }

    @Test
    fun templateIdsAreUniqueAcrossTheCatalogue() {
        val ids = InvitationTemplateCatalog.all.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun templatePreviewColoursAreOpaqueArgbValues() {
        assertFalse(InvitationTemplateCatalog.all.isEmpty())
        InvitationTemplateCatalog.all.forEach { template ->
            assertEquals(0xFF, (template.backgroundStart ushr 24) and 0xFF)
            assertEquals(0xFF, (template.backgroundEnd ushr 24) and 0xFF)
            assertEquals(0xFF, (template.accent ushr 24) and 0xFF)
        }
    }
}
