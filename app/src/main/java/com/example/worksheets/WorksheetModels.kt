package com.example.worksheets

import androidx.annotation.DrawableRes
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId

data class WorksheetChoiceQuestion(
    val promptFa: String,
    val formula: String? = null,
    val options: List<String>,
    val correctIndex: Int
)

data class WorksheetMatchPair(
    val left: String,
    val right: String
)

data class WorksheetTableData(
    val titleFa: String,
    val colRightHeader: String,
    val colLeftHeader: String,
    val rows: List<Pair<String, String>>
)

data class WorksheetRiddle(
    val titleFa: String,
    val clueFa: String,
    val scrambledLetters: String? = null,
    val answerHintFa: String
)

data class WorksheetContent(
    val lesson: LessonModel,
    val fileNameFa: String,
    val pageCount: Int = 2,
    val summaryFa: String,
    val keyPointFa: String,
    val mathFormula: String? = null,
    @DrawableRes val coverImageRes: Int,
    @DrawableRes val visualExerciseImageRes: Int,
    val visualExercisePromptFa: String,
    val descriptiveQuestionFa: String,
    val fillBlankSentenceFa: String,
    val multipleChoiceQuestions: List<WorksheetChoiceQuestion>,
    val matchPairs: List<WorksheetMatchPair>,
    val tableData: WorksheetTableData,
    val riddle: WorksheetRiddle,
    val creativeActivityFa: String,
    val reviewChecklistFa: List<String>,
    val showcaseAssetPdf: String? = null
)

data class BookWorksheetBundle(
    val subjectId: SubjectId,
    val titleFa: String,
    val lessonCount: Int,
    val totalPages: Int,
    val zipFileNameFa: String
)
