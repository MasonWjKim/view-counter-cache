package com.redis.controller

import com.redis.service.ViewCountService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/views")
class ViewController(
    private val viewCountService: ViewCountService
) {
    @PostMapping("/{id}")
    fun increase(@PathVariable id: Long) =
        mapOf("count" to viewCountService.increaseView(id))

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long) =
        mapOf("cached" to (viewCountService.getCachedViewCount(id) ?: 0))
}
