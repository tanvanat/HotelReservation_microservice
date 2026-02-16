package com.triptweak.analyticsservice.repository

import com.triptweak.analyticsservice.domain.AnalyticsEvent
import org.springframework.data.jpa.repository.JpaRepository

interface AnalyticsEventRepository : JpaRepository<AnalyticsEvent, Long>
