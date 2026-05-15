package com.jeevabindu.app

import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class Donor(val name: String, val bloodGroup: String, val location: String, val lastDonation: LocalDate)
data class BloodRequest(val id: Int, val hospital: String, val group: String, val priority: String, var responses: Int = 0)

object JeevaLogic {
    // Calculates eligibility based on 90-day rule [cite: 44]
    fun isEligible(lastDate: LocalDate): Boolean {
        return ChronoUnit.DAYS.between(lastDate, LocalDate.now()) >= 90
    }

    // Mock Data for local usage
    val mockRequests = mutableListOf(
        BloodRequest(1, "City Hospital", "O+", "High"),
        BloodRequest(2, "Life Care", "A-", "Medium"),
        BloodRequest(3, "St. Johns", "B+", "Low")
    )
}