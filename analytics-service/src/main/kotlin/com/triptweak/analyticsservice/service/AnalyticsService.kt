package com.triptweak.analyticsservice.service

import com.triptweak.analyticsservice.domain.AnalyticsEvent
import com.triptweak.analyticsservice.dto.TrackEventRequest
import com.triptweak.analyticsservice.repository.AnalyticsEventRepository
import org.springframework.stereotype.Service

@Service
class AnalyticsService(
    private val repository: AnalyticsEventRepository
) {
    fun trackEvent(req: TrackEventRequest) {
        val event = AnalyticsEvent(
            sessionId = req.sessionId,
            eventName = req.eventName,
            hotelId = req.hotelId,
            variant = req.variant
        )
        repository.save(event)
    }
}
