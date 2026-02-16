package com.triptweak.backend_booking_api.service

import com.triptweak.backend_booking_api.domain.Hotel
import com.triptweak.backend_booking_api.repository.HotelRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.util.Optional

class HotelServiceTest {

    private val hotelRepository: HotelRepository = mock()
    private val hotelService = HotelService(hotelRepository)

    @Test
    fun `should return hotel dto when found`() {
        val id = 1L

        val hotel = Hotel(
            id = id,
            name = "Nice Hotel",
            city = "Bangkok",
            pricePerNight = 1000.0,
            rating = 4.5,
            imageUrl = "img"
        )

        whenever(hotelRepository.findById(id)).thenReturn(Optional.of(hotel))

        // ✅ ของจริงใน HotelService.kt คือ getHotelById
        val result = hotelService.getHotelById(id)

        assertEquals("Nice Hotel", result.name)
        verify(hotelRepository).findById(id)
    }
}
