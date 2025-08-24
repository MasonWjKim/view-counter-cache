package com.redis.service

import com.redis.view.ViewCounterCache
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ViewCountService(
    private val viewCounterCache: ViewCounterCache
) {
    fun increaseView(id: Long): Long =
        viewCounterCache.increaseViewCount(id)

    fun getCachedViewCount(id: Long): Long? =
        viewCounterCache.getCurrentViewCount(id)

    @Scheduled(cron = "*/30 * * * * ?") // 30초마다 flush
    @Transactional
    fun flushViewCountsToDatabase() {
        val keys = viewCounterCache.getAllKeys()

        val idToCount: Map<Long, Long> = keys.mapNotNull { key ->
            val id = key.substringAfterLast(":").toLongOrNull() ?: return@mapNotNull null
            val count = viewCounterCache.getCurrentViewCount(id) ?: return@mapNotNull null
            id to count
        }.toMap()

        idToCount.forEach { (id, count) ->
            println("[flush] $id 번 조회수 $count 반영됨 (DB 시뮬레이션)")
        }

        viewCounterCache.clear()
    }
}
