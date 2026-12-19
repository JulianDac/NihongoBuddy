package com.nihongobuddy.app.data

/**
 * Starter vocabulary and sentence cards adapted from:
 * - NihongoFlow (src/data/kanjiPath.ts — Foundation, Chapter 1, Chapter 2)
 * - User class notes (SeedVocab.txt — 3/10/2026 to 5/12/2026)
 *
 * Bump SEED_VERSION whenever new seed entries are added so existing installs
 * safely merge missing entries without duplicating or resetting SRS progress.
 */
object SeedData {

    const val SEED_VERSION = 2

    val starterVocab: List<VocabEntity> = listOf(
        // --- 3/10/2026: Time, ranges, days & months ---
        VocabEntity(japanese = "時", reading = "じ", meaning = "hour / o'clock", note = "3/10/2026"),
        VocabEntity(japanese = "午前", reading = "ごぜん", meaning = "a.m.", note = "3/10/2026"),
        VocabEntity(japanese = "午後", reading = "ごご", meaning = "p.m.", note = "3/10/2026"),
        VocabEntity(japanese = "分", reading = "ふん・ぷん", meaning = "minute", note = "3/10/2026"),
        VocabEntity(japanese = "半", reading = "はん", meaning = "half (past)", note = "3/10/2026"),
        VocabEntity(japanese = "〜から〜まで", reading = "から・まで", meaning = "from ... to ...", note = "3/10/2026"),
        VocabEntity(japanese = "月曜日", reading = "げつようび", meaning = "Monday", note = "3/10/2026"),
        VocabEntity(japanese = "火曜日", reading = "かようび", meaning = "Tuesday", note = "3/10/2026"),
        VocabEntity(japanese = "水曜日", reading = "すいようび", meaning = "Wednesday", note = "3/10/2026"),
        VocabEntity(japanese = "木曜日", reading = "もくようび", meaning = "Thursday", note = "3/10/2026"),
        VocabEntity(japanese = "金曜日", reading = "きんようび", meaning = "Friday", note = "3/10/2026"),
        VocabEntity(japanese = "土曜日", reading = "どようび", meaning = "Saturday", note = "3/10/2026"),
        VocabEntity(japanese = "日曜日", reading = "にちようび", meaning = "Sunday", note = "3/10/2026"),
        VocabEntity(japanese = "一月", reading = "いちがつ", meaning = "January", note = "3/10/2026"),
        VocabEntity(japanese = "二月", reading = "にがつ", meaning = "February", note = "3/10/2026"),
        VocabEntity(japanese = "三月", reading = "さんがつ", meaning = "March", note = "3/10/2026"),
        VocabEntity(japanese = "四月", reading = "しがつ", meaning = "April", note = "3/10/2026"),
        VocabEntity(japanese = "五月", reading = "ごがつ", meaning = "May", note = "3/10/2026"),
        VocabEntity(japanese = "六月", reading = "ろくがつ", meaning = "June", note = "3/10/2026"),
        VocabEntity(japanese = "七月", reading = "しちがつ", meaning = "July", note = "3/10/2026"),
        VocabEntity(japanese = "八月", reading = "はちがつ", meaning = "August", note = "3/10/2026"),
        VocabEntity(japanese = "九月", reading = "くがつ", meaning = "September", note = "3/10/2026"),
        VocabEntity(japanese = "十月", reading = "じゅうがつ", meaning = "October", note = "3/10/2026"),
        VocabEntity(japanese = "十一月", reading = "じゅういちがつ", meaning = "November", note = "3/10/2026"),
        VocabEntity(japanese = "十二月", reading = "じゅうにがつ", meaning = "December", note = "3/10/2026"),

        // --- 23/10/2026: People, daily verbs, food, hobbies ---
        VocabEntity(japanese = "店員", reading = "てんいん", meaning = "cashier / store clerk", note = "23/10/2026"),
        VocabEntity(japanese = "友だち", reading = "ともだち", meaning = "friend", note = "23/10/2026"),
        VocabEntity(japanese = "客", reading = "きゃく", meaning = "customer", note = "23/10/2026"),
        VocabEntity(japanese = "会います", reading = "あいます", meaning = "to meet (with に)", note = "23/10/2026"),
        VocabEntity(japanese = "起きます", reading = "おきます", meaning = "to wake up", note = "23/10/2026"),
        VocabEntity(japanese = "食べます", reading = "たべます", meaning = "to eat", note = "23/10/2026"),
        VocabEntity(japanese = "読みます", reading = "よみます", meaning = "to read", note = "23/10/2026"),
        VocabEntity(japanese = "飲みます", reading = "のみます", meaning = "to drink", note = "23/10/2026"),
        VocabEntity(japanese = "書きます", reading = "かきます", meaning = "to write", note = "23/10/2026"),
        VocabEntity(japanese = "聞きます", reading = "ききます", meaning = "to listen / ask", note = "23/10/2026"),
        VocabEntity(japanese = "描きます", reading = "かきます", meaning = "to draw", note = "23/10/2026"),
        VocabEntity(japanese = "話します", reading = "はなします", meaning = "to speak", note = "23/10/2026"),
        VocabEntity(japanese = "見ます", reading = "みます", meaning = "to watch / see", note = "23/10/2026"),
        VocabEntity(japanese = "寝ます", reading = "ねます", meaning = "to sleep", note = "23/10/2026"),
        VocabEntity(japanese = "勉強します", reading = "べんきょうします", meaning = "to study", note = "23/10/2026"),
        VocabEntity(japanese = "します", reading = "します", meaning = "to do / play", note = "23/10/2026"),
        VocabEntity(japanese = "撮ります", reading = "とります", meaning = "to take (a photo)", note = "23/10/2026"),
        VocabEntity(japanese = "買います", reading = "かいます", meaning = "to buy / shop", note = "23/10/2026"),
        VocabEntity(japanese = "朝ごはん", reading = "あさごはん", meaning = "breakfast", note = "23/10/2026"),
        VocabEntity(japanese = "昼ごはん", reading = "ひるごはん", meaning = "lunch", note = "23/10/2026"),
        VocabEntity(japanese = "晩ごはん", reading = "ばんごはん", meaning = "dinner", note = "23/10/2026"),
        VocabEntity(japanese = "野菜", reading = "やさい", meaning = "vegetable", note = "23/10/2026"),
        VocabEntity(japanese = "水", reading = "みず", meaning = "water", note = "23/10/2026"),
        VocabEntity(japanese = "ジュース", reading = "じゅーす", meaning = "juice", note = "23/10/2026"),
        VocabEntity(japanese = "パン", reading = "ぱん", meaning = "bread", note = "23/10/2026"),
        VocabEntity(japanese = "コーヒー", reading = "こーひー", meaning = "coffee", note = "23/10/2026"),
        VocabEntity(japanese = "卵", reading = "たまご", meaning = "egg", note = "23/10/2026"),
        VocabEntity(japanese = "牛乳", reading = "ぎゅうにゅう", meaning = "milk", note = "23/10/2026"),
        VocabEntity(japanese = "肉", reading = "にく", meaning = "meat", note = "23/10/2026"),
        VocabEntity(japanese = "ビール", reading = "びーる", meaning = "beer", note = "23/10/2026"),
        VocabEntity(japanese = "魚", reading = "さかな", meaning = "fish", note = "23/10/2026"),
        VocabEntity(japanese = "ワイン", reading = "わいん", meaning = "wine", note = "23/10/2026"),
        VocabEntity(japanese = "お酒", reading = "おさけ", meaning = "sake / alcohol", note = "23/10/2026"),
        VocabEntity(japanese = "お茶", reading = "おちゃ", meaning = "tea", note = "23/10/2026"),
        VocabEntity(japanese = "音楽", reading = "おんがく", meaning = "music", note = "23/10/2026"),
        VocabEntity(japanese = "絵", reading = "え", meaning = "picture / drawing", note = "23/10/2026"),
        VocabEntity(japanese = "映画", reading = "えいが", meaning = "movie", note = "23/10/2026"),
        VocabEntity(japanese = "レポート", reading = "れぽーと", meaning = "report", note = "23/10/2026"),
        VocabEntity(japanese = "テレビ", reading = "てれび", meaning = "TV", note = "23/10/2026"),
        VocabEntity(japanese = "サッカー", reading = "さっかー", meaning = "soccer", note = "23/10/2026"),
        VocabEntity(japanese = "テニス", reading = "てにす", meaning = "tennis", note = "23/10/2026"),
        VocabEntity(japanese = "写真", reading = "しゃしん", meaning = "photo", note = "23/10/2026"),
        VocabEntity(japanese = "宿題", reading = "しゅくだい", meaning = "homework", note = "23/10/2026"),
        VocabEntity(japanese = "新聞", reading = "しんぶん", meaning = "newspaper", note = "23/10/2026"),
        VocabEntity(japanese = "寿司", reading = "すし", meaning = "sushi", note = "23/10/2026"),
        VocabEntity(japanese = "雑誌", reading = "ざっし", meaning = "magazine", note = "23/10/2026"),

        // --- 24/10/2026: Kanji, directions, school & people ---
        VocabEntity(japanese = "辞書", reading = "じしょ", meaning = "dictionary", note = "24/10/2026"),
        VocabEntity(japanese = "工", reading = "こう", meaning = "craft / construction (kanji)", note = "24/10/2026"),
        VocabEntity(japanese = "教室", reading = "きょうしつ", meaning = "classroom", note = "24/10/2026"),
        VocabEntity(japanese = "左", reading = "ひだり", meaning = "left", note = "24/10/2026"),
        VocabEntity(japanese = "右", reading = "みぎ", meaning = "right", note = "24/10/2026"),
        VocabEntity(japanese = "東", reading = "ひがし", meaning = "east", note = "24/10/2026"),
        VocabEntity(japanese = "西", reading = "にし", meaning = "west", note = "24/10/2026"),
        VocabEntity(japanese = "南", reading = "みなみ", meaning = "south", note = "24/10/2026"),
        VocabEntity(japanese = "北", reading = "きた", meaning = "north", note = "24/10/2026"),
        VocabEntity(japanese = "田", reading = "た", meaning = "rice field", note = "24/10/2026"),
        VocabEntity(japanese = "力", reading = "ちから", meaning = "power / strength", note = "24/10/2026"),
        VocabEntity(japanese = "男", reading = "おとこ", meaning = "man / male", note = "24/10/2026"),
        VocabEntity(japanese = "女", reading = "おんな", meaning = "woman / female", note = "24/10/2026"),
        VocabEntity(japanese = "子", reading = "こ", meaning = "child", note = "24/10/2026"),
        VocabEntity(japanese = "学", reading = "がく・まな", meaning = "learn / school (kanji)", note = "24/10/2026"),
        VocabEntity(japanese = "生", reading = "せい・うまれる", meaning = "birth / life (kanji)", note = "24/10/2026"),
        VocabEntity(japanese = "先", reading = "さき・せん", meaning = "ahead / previous", note = "24/10/2026"),
        VocabEntity(japanese = "学生", reading = "がくせい", meaning = "student", note = "24/10/2026"),
        VocabEntity(japanese = "先生", reading = "せんせい", meaning = "teacher", note = "24/10/2026"),

        // --- 21/11/2026: Work, rest & relative time ---
        VocabEntity(japanese = "休み", reading = "やすみ", meaning = "a break / holiday", note = "21/11/2026"),
        VocabEntity(japanese = "働", reading = "はたら", meaning = "work (kanji)", note = "21/11/2026"),
        VocabEntity(japanese = "休みます", reading = "やすみます", meaning = "to take a break / rest", note = "21/11/2026"),
        VocabEntity(japanese = "働きます", reading = "はたらきます", meaning = "to work", note = "21/11/2026"),
        VocabEntity(japanese = "今日", reading = "きょう", meaning = "today", note = "21/11/2026"),
        VocabEntity(japanese = "明日", reading = "あした", meaning = "tomorrow", note = "21/11/2026"),
        VocabEntity(japanese = "昨日", reading = "きのう", meaning = "yesterday", note = "21/11/2026"),
        VocabEntity(japanese = "明後日", reading = "あさって", meaning = "day after tomorrow", note = "21/11/2026"),
        VocabEntity(japanese = "一昨日", reading = "おととい", meaning = "day before yesterday", note = "21/11/2026"),
        VocabEntity(japanese = "今週", reading = "こんしゅう", meaning = "this week", note = "21/11/2026"),
        VocabEntity(japanese = "来週", reading = "らいしゅう", meaning = "next week", note = "21/11/2026"),
        VocabEntity(japanese = "先週", reading = "せんしゅう", meaning = "last week", note = "21/11/2026"),
        VocabEntity(japanese = "再来週", reading = "さらいしゅう", meaning = "week after next", note = "21/11/2026"),
        VocabEntity(japanese = "先々週", reading = "せんせんしゅう", meaning = "week before last", note = "21/11/2026"),
        VocabEntity(japanese = "今月", reading = "こんげつ", meaning = "this month", note = "21/11/2026"),
        VocabEntity(japanese = "来月", reading = "らいげつ", meaning = "next month", note = "21/11/2026"),
        VocabEntity(japanese = "先月", reading = "せんげつ", meaning = "last month", note = "21/11/2026"),
        VocabEntity(japanese = "再来月", reading = "さらいげつ", meaning = "month after next", note = "21/11/2026"),
        VocabEntity(japanese = "先々月", reading = "せんせんげつ", meaning = "month before last", note = "21/11/2026"),
        VocabEntity(japanese = "今年", reading = "ことし", meaning = "this year", note = "21/11/2026"),
        VocabEntity(japanese = "来年", reading = "らいねん", meaning = "next year", note = "21/11/2026"),
        VocabEntity(japanese = "去年", reading = "きょねん", meaning = "last year", note = "21/11/2026"),
        VocabEntity(japanese = "再来年", reading = "さらいねん", meaning = "year after next", note = "21/11/2026"),
        VocabEntity(japanese = "一昨年", reading = "おととし", meaning = "year before last", note = "21/11/2026"),
        VocabEntity(japanese = "いつ", reading = "いつ", meaning = "when", note = "21/11/2026"),

        // --- 5/12/2026: Errands, family & positions ---
        VocabEntity(japanese = "アルバイト", reading = "あるばいと", meaning = "part-time job", note = "5/12/2026"),
        VocabEntity(japanese = "テスト", reading = "てすと", meaning = "test", note = "5/12/2026"),
        VocabEntity(japanese = "時間", reading = "じかん", meaning = "time", note = "5/12/2026"),
        VocabEntity(japanese = "お金", reading = "おかね", meaning = "money", note = "5/12/2026"),
        VocabEntity(japanese = "用事に行きます", reading = "ようじにいきます", meaning = "to go on errands", note = "5/12/2026"),
        VocabEntity(japanese = "約束", reading = "やくそく", meaning = "appointment / promise", note = "5/12/2026"),
        VocabEntity(japanese = "兄弟", reading = "きょうだい", meaning = "siblings", note = "5/12/2026"),
        VocabEntity(japanese = "家族", reading = "かぞく", meaning = "family", note = "5/12/2026"),
        VocabEntity(japanese = "上", reading = "うえ", meaning = "on top / above", note = "5/12/2026"),
        VocabEntity(japanese = "近く", reading = "ちかく", meaning = "near / nearby", note = "5/12/2026"),
        VocabEntity(japanese = "下", reading = "した", meaning = "below / under", note = "5/12/2026"),
        VocabEntity(japanese = "中", reading = "なか", meaning = "middle / inside", note = "5/12/2026"),
        VocabEntity(japanese = "前", reading = "まえ", meaning = "in front / before", note = "5/12/2026"),
        VocabEntity(japanese = "間", reading = "あいだ", meaning = "between / interval", note = "5/12/2026"),
        VocabEntity(japanese = "後ろ", reading = "うしろ", meaning = "behind / after", note = "5/12/2026"),
        VocabEntity(japanese = "外", reading = "そと", meaning = "outside", note = "5/12/2026"),
        VocabEntity(japanese = "去", reading = "きょ・さる", meaning = "past / to leave (kanji)", note = "5/12/2026"),
        VocabEntity(japanese = "何", reading = "なに・なん", meaning = "what", note = "5/12/2026"),
        VocabEntity(japanese = "母", reading = "はは", meaning = "my mother", note = "5/12/2026"),
        VocabEntity(japanese = "父", reading = "ちち", meaning = "my father", note = "5/12/2026"),
        VocabEntity(japanese = "お父さん", reading = "おとうさん", meaning = "father (polite)", note = "5/12/2026"),
        VocabEntity(japanese = "毎", reading = "まい", meaning = "every", note = "5/12/2026"),
        VocabEntity(japanese = "王", reading = "おう", meaning = "king", note = "5/12/2026"),
        VocabEntity(japanese = "国", reading = "くに・こく", meaning = "country", note = "5/12/2026"),

        // --- NihongoFlow core carryover ---
        VocabEntity(japanese = "私", reading = "わたし", meaning = "I / me", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "家", reading = "いえ", meaning = "home / house", note = "NihongoFlow Ch.2"),
        VocabEntity(japanese = "学校", reading = "がっこう", meaning = "school", note = "NihongoFlow Ch.2"),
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
        // --- Core grammar requested: location, time range, destination/month, return time, AのB ---
        SentenceCardEntity(
            japanese = "テーブルの上にねこがいます。",
            hiraganaReading = "てーぶるのうえにねこがいます",
            englishMeaning = "There is a cat on top of the table.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "九時から五時まで働きます。",
            hiraganaReading = "くじからごじまではたらきます",
            englishMeaning = "I work from nine to five.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "三月に日本へ行きます。",
            hiraganaReading = "さんがつににほんへいきます",
            englishMeaning = "I am going to Japan in March.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "午前四時に家に帰ります。",
            hiraganaReading = "ごぜんよじにいえにかえります",
            englishMeaning = "I come back home at four a.m.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "このチョコレートはフランスのチョコレートです。",
            hiraganaReading = "このちょこれーとはふらんすのちょこれーとです",
            englishMeaning = "This chocolate is French chocolate.",
            source = "seed"
        ),

        // --- Past tense (でした / 〜ました) ---
        SentenceCardEntity(
            japanese = "昨日は休みでした。",
            hiraganaReading = "きのうはやすみでした",
            englishMeaning = "Yesterday was a day off.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "昨日、友だちに会いました。",
            hiraganaReading = "きのうともだちにあいました",
            englishMeaning = "Yesterday, I met a friend.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "晩ごはんに寿司を食べました。",
            hiraganaReading = "ばんごはんにすしをたべました",
            englishMeaning = "I ate sushi for dinner.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "先週、映画を見ました。",
            hiraganaReading = "せんしゅうえいがをみました",
            englishMeaning = "Last week, I watched a movie.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "去年、私は学生でした。",
            hiraganaReading = "きょねんわたしはがくせいでした",
            englishMeaning = "Last year, I was a student.",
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

        // --- Negative form (じゃありません / 〜ません / 〜ませんでした) ---
        SentenceCardEntity(
            japanese = "私は先生じゃありません。",
            hiraganaReading = "わたしはせんせいじゃありません",
            englishMeaning = "I am not a teacher.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "明日は働きません。",
            hiraganaReading = "あしたははたらきません",
            englishMeaning = "I am not working tomorrow.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "コーヒーを飲みません。",
            hiraganaReading = "こーひーをのみません",
            englishMeaning = "I don't drink coffee.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "昨日はテレビを見ませんでした。",
            hiraganaReading = "きのうはてれびをみませんでした",
            englishMeaning = "Yesterday, I didn't watch TV.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "朝ごはんを食べませんでした。",
            hiraganaReading = "あさごはんをたべませんでした",
            englishMeaning = "I didn't eat breakfast.",
            source = "seed"
        ),

        // --- Positions & existence (上/下/中/前/後ろ/近く/間) ---
        SentenceCardEntity(
            japanese = "辞書は本の下にあります。",
            hiraganaReading = "じしょはほんのしたにあります",
            englishMeaning = "The dictionary is under the book.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "学生は教室の中にいます。",
            hiraganaReading = "がくせいはきょうしつのなかにいます",
            englishMeaning = "The students are inside the classroom.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "駅の近くに学校があります。",
            hiraganaReading = "えきのちかくにがっこうがあります",
            englishMeaning = "There is a school near the station.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "先生は男の人と女の人の間にいます。",
            hiraganaReading = "せんせいはおとこのひととおんなのひとのあいだにいます",
            englishMeaning = "The teacher is between the man and the woman.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "家は駅の右にあります。",
            hiraganaReading = "いえはえきのみぎにあります",
            englishMeaning = "The house is to the right of the station.",
            source = "seed"
        ),

        // --- Daily verbs, questions, time ranges & NihongoFlow sentences ---
        SentenceCardEntity(
            japanese = "月曜日から金曜日まで勉強します。",
            hiraganaReading = "げつようびからきんようびまでべんきょうします",
            englishMeaning = "I study from Monday to Friday.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "テストはいつですか。",
            hiraganaReading = "てすとはいつですか",
            englishMeaning = "When is the test?",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "今朝、何を食べましたか。",
            hiraganaReading = "けさなにをたべましたか",
            englishMeaning = "What did you eat this morning?",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "来週、用事に行きます。",
            hiraganaReading = "らいしゅうようじにいきます",
            englishMeaning = "Next week, I'm going on errands.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "朝ごはんにパンと卵を食べます。",
            hiraganaReading = "あさごはんにぱんとたまごをたべます",
            englishMeaning = "I eat bread and eggs for breakfast.",
            source = "seed"
        ),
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
            japanese = "土曜日に家族と写真を撮ります。",
            hiraganaReading = "どようびにかぞくとしゃしんをとります",
            englishMeaning = "On Saturday, I take photos with my family.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "駅で新聞を買います。",
            hiraganaReading = "えきでしんぶんをかいます",
            englishMeaning = "I buy a newspaper at the station.",
            source = "seed"
        ),
        SentenceCardEntity(
            japanese = "お父さんは今、仕事をしています。",
            hiraganaReading = "おとうさんはいましごとをしています",
            englishMeaning = "My father is working right now.",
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
    )
}
