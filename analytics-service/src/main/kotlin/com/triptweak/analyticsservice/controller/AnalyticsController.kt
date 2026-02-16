package com.triptweak.analyticsservice.controller

import com.triptweak.analyticsservice.dto.TrackEventRequest
import com.triptweak.analyticsservice.service.AnalyticsService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/analytics")
class AnalyticsController(
    private val analyticsService: AnalyticsService
) {

    @PostMapping("/track")
    fun track(@RequestBody req: TrackEventRequest) {
        analyticsService.trackEvent(req)
    }
}
