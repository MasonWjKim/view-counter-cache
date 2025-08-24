package com.redis.view

import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Component

@Component
class ViewCounterCache(
    private val redisTemplate: StringRedisTemplate
) {
    private val keyPrefix = "view:notice:"

    fun increaseViewCount(id: Long): Long =
        redisTemplate.opsForValue().increment("$keyPrefix$id") ?: 0

    fun getCurrentViewCount(id: Long): Long? =
        redisTemplate.opsForValue().get("$keyPrefix$id")?.toLongOrNull()

    fun getAllKeys(): Set<String> =
        redisTemplate.keys("$keyPrefix*")

    fun clear() {
        val keys = getAllKeys()
        if (keys.isNotEmpty()) {
            redisTemplate.delete(keys)
        }
    }
}