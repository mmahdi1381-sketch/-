package com.example.data.seed

import com.example.domain.model.SubjectId
import com.example.domain.model.SubjectModel

object SeedMathLessons {

    val mathSubject = SubjectModel(
        id = SubjectId.MATH,
        titleFa = "ریاضی",
        descriptionFa = "تمام ۷ فصل کتاب ریاضی پنجم (چاپ ۱۴۰۵) همراه با تصاویر برش‌خوردهٔ کسرها و آزمون هر فصل",
        mapZoneNameFa = "ریاضی‌کده",
        chapters = SeedMathChapters1to4.chapters + SeedMathChapters5to7.chapters
    )

    val scienceSubject = SubjectModel(
        id = SubjectId.SCIENCE,
        titleFa = "علوم",
        descriptionFa = "کامل کتاب ۱۴۰۵: تمام ۱۲ درس از زنگ علوم و ماده تا بدن انسان، ماشین‌های ساده، خاک و گیاهان",
        mapZoneNameFa = "جنگل علوم",
        chapters = SeedScienceChapters1to2.chapters + SeedScienceChapters3to4.chapters
    )
}
