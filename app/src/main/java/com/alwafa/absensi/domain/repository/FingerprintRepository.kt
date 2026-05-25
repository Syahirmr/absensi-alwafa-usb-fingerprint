package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.FingerprintTemplate

interface FingerprintRepository {
    fun getFingerprintsByStudent(studentId: String): List<FingerprintTemplate>
    fun enrollFingerprint(fingerprintTemplate: FingerprintTemplate): FingerprintTemplate
    fun deactivateFingerprint(id: String): Boolean
}
