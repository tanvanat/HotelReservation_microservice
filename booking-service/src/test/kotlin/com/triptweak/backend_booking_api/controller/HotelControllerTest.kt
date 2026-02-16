package com.triptweak.backend_booking_api.controller

import com.triptweak.backend_booking_api.service.HotelService
import org.junit.jupiter.api.Test
import org.mockito.kotlin.whenever
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@WebMvcTest(HotelController::class)
class HotelControllerTest {

    @Autowired
    lateinit var mockMvc: MockMvc

    @MockBean
    lateinit var hotelService: HotelService

    @Test
    fun `GET hotel returns 200`() {
        // TODO: ตรงนี้ต้องให้ return type ตรงกับ method จริงของคุณ
        // whenever(hotelService.getHotel(1)).thenReturn(HotelDto(1, "Nice Hotel"))

        mockMvc.perform(get("/api/hotels/1"))
            .andExpect(status().isOk)
            // TODO: jsonPath นี้ต้องตรงกับ response จริง
            // .andExpect(jsonPath("$.name").value("Nice Hotel"))
    }
}
