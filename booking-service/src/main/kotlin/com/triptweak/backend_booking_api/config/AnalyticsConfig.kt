package com.triptweak.bookingservice.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Configuration

@ConfigurationProperties(prefix = "analytics")
data class AnalyticsProperties(
    var baseUrl: String = "http://localhost:8082"
)

@Configuration
@EnableConfigurationProperties(AnalyticsProperties::class)
class AnalyticsConfig
