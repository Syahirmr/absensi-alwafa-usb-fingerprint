package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.Activity

interface ActivityRepository {
    fun getActivities(): List<Activity>
    fun getActiveActivities(): List<Activity>
    fun getActivityById(id: String): Activity?
}
