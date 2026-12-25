package com.example.data.remote

import com.squareup.moshi.Json
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * API-ready contract for future WordPress REST API integration.
 * No live backend is connected in this local demo version.
 */
data class WpRenderedText(
    @Json(name = "rendered") val rendered: String
)

data class WpLessonDto(
    @Json(name = "id") val id: Long,
    @Json(name = "title") val title: WpRenderedText,
    @Json(name = "excerpt") val excerpt: WpRenderedText,
    @Json(name = "content") val content: WpRenderedText,
    @Json(name = "categories") val categories: List<Int> = emptyList()
)

interface WordPressApiService {
    @GET("wp-json/wp/v2/posts")
    suspend fun fetchEducationalPosts(
        @Query("per_page") perPage: Int = 20,
        @Query("page") page: Int = 1,
        @Query("search") search: String? = null
    ): List<WpLessonDto>

    @GET("wp-json/wp/v2/categories")
    suspend fun fetchCategories(): List<Map<String, Any>>
}
