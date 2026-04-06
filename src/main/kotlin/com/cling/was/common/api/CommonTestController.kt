package com.cling.was.common.api

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/common/test")
class CommonTestController {

    @GetMapping("/ping")
    fun ping(): CommonTestResponse {
        return CommonTestResponse(
            code = "COMMON_TEST_OK",
            message = "common test pong",
        )
    }
}

