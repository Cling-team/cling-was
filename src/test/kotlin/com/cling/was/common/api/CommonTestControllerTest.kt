package com.cling.was.common.api

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@WebMvcTest(CommonTestController::class)
@AutoConfigureMockMvc(addFilters = false)
class CommonTestControllerTest(
    @Autowired private val mockMvc: MockMvc,
) {

    @Test
    fun `ping api returns common test response`() {
        mockMvc.perform(get("/api/common/test/ping"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.code").value("COMMON_TEST_OK"))
            .andExpect(jsonPath("$.message").value("common test pong"))
    }
}
