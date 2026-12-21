package com.invitecraft.core

/** Validates invitation titles without restricting the writing system. */
object InvitationTitleValidator {
    private const val MAX_TITLE_LENGTH = 60
    fun isValid(title: String): Boolean = title.isNotBlank() && title.length <= MAX_TITLE_LENGTH
}
