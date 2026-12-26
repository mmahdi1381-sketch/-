package com.example.data.remote

import com.squareup.moshi.Json
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit contract for the Panjomestan WordPress REST API (https://panjomestan.ir/).
 * Reads only public published posts; no student or private account data is ever sent.
 */
data class WpRenderedText(
    @Json(name = "rendered") val rendered: String = ""
)

data class WpLessonDto(
    @Json(name = "id") val id: Long,
    @Json(name = "date") val date: String = "",
    @Json(name = "link") val link: String = "",
    @Json(name = "status") val status: String = "publish",
    @Json(name = "title") val title: WpRenderedText = WpRenderedText(),
    @Json(name = "excerpt") val excerpt: WpRenderedText = WpRenderedText(),
    @Json(name = "content") val content: WpRenderedText = WpRenderedText(),
    @Json(name = "categories") val categories: List<Int> = emptyList()
)

interface WordPressApiService {
    @GET("wp-json/wp/v2/posts")
    suspend fun fetchEducationalPosts(
        @Query("per_page") perPage: Int = 10,
        @Query("page") page: Int = 1,
        @Query("search") search: String? = null
    ): List<WpLessonDto>

    @GET("wp-json/wp/v2/categories")
    suspend fun fetchCategories(): List<Map<String, Any>>
}
