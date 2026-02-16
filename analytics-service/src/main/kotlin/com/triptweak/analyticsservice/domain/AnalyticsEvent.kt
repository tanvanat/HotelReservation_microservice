package com.triptweak.analyticsservice.domain

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "analytics_events")
data class AnalyticsEvent(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val sessionId: String,
    val eventName: String,
    val hotelId: Long?,
    val variant: String,
    val createdAt: Instant = Instant.now()
)
