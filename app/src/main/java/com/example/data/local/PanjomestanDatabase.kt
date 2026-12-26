package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val subjectKey: String,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val modeTitleFa: String,
    val subjectKey: String,
    val score: Int,
    val total: Int,
    val starsEarned: Int,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val resourceId: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "recent_resources")
data class RecentResourceEntity(
    @PrimaryKey val resourceId: String,
    val viewedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "notifications")
data class AppNotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleFa: String,
    val messageFa: String,
    val type: String, // mission, achievement, content, challenge, lesson, assignment
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "teacher_assignments")
data class TeacherAssignmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleFa: String,
    val subjectFa: String,
    val classNameFa: String,
    val dueDateFa: String,
    val typeFa: String, // تمرین / آزمون / کاربرگ
    val createdAt: Long = System.currentTimeMillis()
)

@Dao
interface PanjomestanDao {
    @Query("SELECT * FROM lesson_progress ORDER BY completedAt DESC")
    fun observeCompletedLessons(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress")
    suspend fun getCompletedLessonsSnapshot(): List<LessonProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markLessonCompleted(entity: LessonProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletedLessons(entities: List<LessonProgressEntity>)

    @Query("DELETE FROM lesson_progress")
    suspend fun clearCompletedLessons()

    @Query("SELECT * FROM quiz_attempts ORDER BY createdAt DESC LIMIT 30")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Query("SELECT * FROM bookmarks ORDER BY createdAt DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(entity: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE resourceId = :resourceId")
    suspend fun removeBookmark(resourceId: String)

    @Query("SELECT * FROM recent_resources ORDER BY viewedAt DESC LIMIT 10")
    fun observeRecentResources(): Flow<List<RecentResourceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun recordRecentResource(entity: RecentResourceEntity)

    @Query("SELECT * FROM notifications ORDER BY createdAt DESC")
    fun observeNotifications(): Flow<List<AppNotificationEntity>>

    @Insert
    suspend fun insertNotification(notification: AppNotificationEntity)

    @Query("UPDATE notifications SET isRead = 1 WHERE id = :id")
    suspend fun markNotificationRead(id: Long)

    @Query("UPDATE notifications SET isRead = 1")
    suspend fun markAllNotificationsRead()

    @Query("SELECT COUNT(*) FROM notifications")
    suspend fun countNotifications(): Int

    @Query("SELECT * FROM teacher_assignments ORDER BY createdAt DESC")
    fun observeAssignments(): Flow<List<TeacherAssignmentEntity>>

    @Insert
    suspend fun insertAssignment(assignment: TeacherAssignmentEntity)

    @Query("DELETE FROM teacher_assignments WHERE id = :id")
    suspend fun deleteAssignment(id: Long)

    @Query("SELECT COUNT(*) FROM teacher_assignments")
    suspend fun countAssignments(): Int
}

@Database(
    entities = [
        LessonProgressEntity::class,
        QuizAttemptEntity::class,
        BookmarkEntity::class,
        RecentResourceEntity::class,
        AppNotificationEntity::class,
        TeacherAssignmentEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class PanjomestanDatabase : RoomDatabase() {
    abstract fun dao(): PanjomestanDao

    companion object {
        @Volatile
        private var INSTANCE: PanjomestanDatabase? = null

        fun getInstance(context: Context): PanjomestanDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    PanjomestanDatabase::class.java,
                    "panjomestan_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
