package com.triptweak.backend_booking_api.client

import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient

data class TrackEventRequest(
    val sessionId: String,
    val eventName: String,
    val hotelId: Long?,
    val variant: String
)

@Component
class AnalyticsClient(
    builder: WebClient.Builder
) {
    private val webClient = builder
        .baseUrl(System.getenv("ANALYTICS_BASE_URL") ?: "http://localhost:8082")
        .build()

    fun trackEvent(req: TrackEventRequest) {
        webClient.post()
            .uri("/api/analytics/track")
            .bodyValue(req)
            .retrieve()
            .bodyToMono(String::class.java)
            .block()
    }
}
