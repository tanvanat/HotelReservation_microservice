package com.triptweak.analyticsservice.dto

data class TrackEventRequest(
    val sessionId: String,
    val eventName: String,
    val hotelId: Long?,
    val variant: String
)
