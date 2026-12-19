package com.nihongobuddy.app.data

/**
 * Starter vocabulary and sentence cards adapted from the NihongoFlow project
 * (src/data/kanjiPath.ts — Foundation, Chapter 1, and Chapter 2).
 */
object SeedData {
    val starterVocab: List<VocabEntity> = listOf(
        VocabEntity(japanese = "私", reading = "わたし", meaning = "I / me", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "友だち", reading = "ともだち", meaning = "friend", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "家", reading = "いえ", meaning = "home / house", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "学校", reading = "がっこう", meaning = "school", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "学生", reading = "がくせい", meaning = "student", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "先生", reading = "せんせい", meaning = "teacher", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "休み", reading = "やすみ", meaning = "rest / holiday", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "駅", reading = "えき", meaning = "station", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "本", reading = "ほん", meaning = "book", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "日本", reading = "にほん", meaning = "Japan", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "百円", reading = "ひゃくえん", meaning = "one hundred yen", note = "NihongoFlow Ch.1"),
        VocabEntity(japanese = "千円", reading = "せんえん", meaning = "one thousand yen", note = "NihongoFlow Ch.1"),
        VocabEntity(japanese = "一万円", reading = "いちまんえん", meaning = "ten thousand yen", note = "NihongoFlow Ch.1"),
        VocabEntity(japanese = "雨", reading = "あめ", meaning = "rain", note = "NihongoFlow Foundation"),
        VocabEntity(japanese = "山", reading = "やま", meaning = "mountain", note = "NihongoFlow Foundation"),
        VocabEntity(japanese = "川", reading = "かわ", meaning = "river", note = "NihongoFlow Foundation"),
    )

    val starterSentences: List<SentenceCardEntity> = listOf(
        SentenceCardEntity(
            japanese = "午後三時にともだちとあいます。",
            hiraganaReading = "ごごさんじにともだちとあいます",
            englishMeaning = "I am meeting a friend at three o'clock p.m.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "火曜日は七時にねます。",
            hiraganaReading = "かようびはしちじにねます",
            englishMeaning = "On Tuesday, I go to sleep at seven o'clock.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "これは百円です。",
            hiraganaReading = "これはひゃくえんです",
            englishMeaning = "This is one hundred yen.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "これは二千円です。",
            hiraganaReading = "これはにせんえんです",
            englishMeaning = "This is two thousand yen.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "これは一万円です。",
            hiraganaReading = "これはいちまんえんです",
            englishMeaning = "This is ten thousand yen.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "土曜日にかいます。",
            hiraganaReading = "どようびにかいます",
            englishMeaning = "I will buy it on Saturday.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "一年まえ、わたしはがくせいでした。",
            hiraganaReading = "いちねんまえわたしはがくせいでした",
            englishMeaning = "One year ago, I was a student.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "三月にともだちとあいました。",
            hiraganaReading = "さんがつにともだちとあいました",
            englishMeaning = "I met a friend in March.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "金曜日に二人でいきます。",
            hiraganaReading = "きんようびにふたりでいきます",
            englishMeaning = "On Friday, the two of us will go together.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "わたしは学生です。",
            hiraganaReading = "わたしはがくせいです",
            englishMeaning = "I am a student.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "先生は学校にいます。",
            hiraganaReading = "せんせいはがっこうにいます",
            englishMeaning = "The teacher is at school.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "駅で本をかいます。",
            hiraganaReading = "えきでほんをかいます",
            englishMeaning = "I buy a book at the station.",
            source = "seed"
        ),
    )
}
