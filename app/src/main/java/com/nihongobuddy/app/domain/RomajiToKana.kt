package com.nihongobuddy.app.domain

/**
 * Lightweight, deterministic WanaKana-style romaji → hiragana converter
 * and reading comparator. Handles both Hepburn (shi, chi, tsu, fu) and
 * Kunrei/Nihon-shiki (si, ti, tu, hu), double consonants, and particle
 * pronunciation equivalence (wa/ha, e/he, o/wo).
 */
object RomajiToKana {

    private val trigraphs = mapOf(
        "kya" to "きゃ", "kyu" to "きゅ", "kyo" to "きょ",
        "gya" to "ぎゃ", "gyu" to "ぎゅ", "gyo" to "ぎょ",
        "sha" to "しゃ", "shu" to "しゅ", "sho" to "しょ",
        "sya" to "しゃ", "syu" to "しゅ", "syo" to "しょ",
        "zha" to "じゃ", "zhu" to "じゅ", "zho" to "じょ",
        "jya" to "じゃ", "jyu" to "じゅ", "jyo" to "じょ",
        "zya" to "じゃ", "zyu" to "じゅ", "zyo" to "じょ",
        "cha" to "ちゃ", "chu" to "ちゅ", "cho" to "ちょ",
        "tya" to "ちゃ", "tyu" to "ちゅ", "tyo" to "ちょ",
        "cya" to "ちゃ", "cyu" to "ちゅ", "cyo" to "ちょ",
        "dha" to "でゃ", "dhu" to "でゅ", "dho" to "でょ",
        "dya" to "ぢゃ", "dyu" to "ぢゅ", "dyo" to "ぢょ",
        "nya" to "にゃ", "nyu" to "にゅ", "nyo" to "にょ",
        "hya" to "ひゃ", "hyu" to "ひゅ", "hyo" to "ひょ",
        "bya" to "びゃ", "byu" to "びゅ", "byo" to "びょ",
        "pya" to "ぴゃ", "pyu" to "ぴゅ", "pyo" to "ぴょ",
        "mya" to "みゃ", "myu" to "みゅ", "myo" to "みょ",
        "rya" to "りゃ", "ryu" to "りゅ", "ryo" to "りょ",
        "shi" to "し", "chi" to "ち", "tsu" to "つ", "dzu" to "づ",
        "xtu" to "っ", "ltu" to "っ", "xya" to "ゃ", "lya" to "ゃ",
        "xyu" to "ゅ", "lyu" to "ゅ", "xyo" to "ょ", "lyo" to "ょ",
    )

    private val digraphs = mapOf(
        "ka" to "か", "ki" to "き", "ku" to "く", "ke" to "け", "ko" to "こ",
        "ga" to "が", "gi" to "ぎ", "gu" to "ぐ", "ge" to "げ", "go" to "ご",
        "sa" to "さ", "si" to "し", "su" to "す", "se" to "せ", "so" to "そ",
        "za" to "ざ", "zi" to "じ", "zu" to "ず", "ze" to "ぜ", "zo" to "ぞ",
        "ja" to "じゃ", "ji" to "じ", "ju" to "じゅ", "je" to "じぇ", "jo" to "じょ",
        "ta" to "た", "ti" to "ち", "tu" to "つ", "te" to "て", "to" to "と",
        "da" to "だ", "di" to "ぢ", "du" to "づ", "de" to "で", "do" to "ど",
        "na" to "な", "ni" to "に", "nu" to "ぬ", "ne" to "ね", "no" to "の",
        "ha" to "は", "hi" to "ひ", "hu" to "ふ", "he" to "へ", "ho" to "ほ",
        "fu" to "ふ", "fa" to "ふぁ", "fi" to "ふぃ", "fe" to "ふぇ", "fo" to "ふぉ",
        "ba" to "ば", "bi" to "び", "bu" to "ぶ", "be" to "べ", "bo" to "ぼ",
        "pa" to "ぱ", "pi" to "ぴ", "pu" to "ぷ", "pe" to "ぺ", "po" to "ぽ",
        "ma" to "ま", "mi" to "み", "mu" to "む", "me" to "め", "mo" to "も",
        "ya" to "や", "yu" to "ゆ", "yo" to "よ",
        "ra" to "ら", "ri" to "り", "ru" to "る", "re" to "れ", "ro" to "ろ",
        "wa" to "わ", "wi" to "ゐ", "we" to "ゑ", "wo" to "を",
        "nn" to "ん", "n'" to "ん",
        "xa" to "ぁ", "la" to "ぁ", "xi" to "ぃ", "li" to "ぃ",
        "xu" to "ぅ", "lu" to "ぅ", "xe" to "ぇ", "le" to "ぇ",
        "xo" to "ぉ", "lo" to "ぉ",
    )

    private val monographs = mapOf(
        'a' to "あ", 'i' to "い", 'u' to "う", 'e' to "え", 'o' to "お"
    )

    private val vowels = setOf('a', 'i', 'u', 'e', 'o')

    /**
     * Converts romaji (or mixed romaji/kana) text into hiragana.
     */
    fun toHiragana(input: String): String {
        val cleaned = input.lowercase().trim()
        val sb = StringBuilder()
        var i = 0
        while (i < cleaned.length) {
            val ch = cleaned[i]

            // Skip spaces and common punctuation
            if (ch.isWhitespace() || ch in ".,!?。、！？「」『』()（）-ー〜~・\"'") {
                i++
                continue
            }

            // Keep existing hiragana; convert katakana to hiragana
            if (ch in '\u3041'..'\u3096') {
                sb.append(ch)
                i++
                continue
            }
            if (ch in '\u30A1'..'\u30F6') {
                sb.append((ch.code - 0x60).toChar())
                i++
                continue
            }

            // Handle double consonants (e.g., kk -> っk, tch -> っち)
            if (i + 1 < cleaned.length && ch !in vowels && ch != 'n') {
                val next = cleaned[i + 1]
                if ((ch == next && ch.isLetter()) || (ch == 't' && next == 'c')) {
                    sb.append('っ')
                    i++
                    continue
                }
            }

            // Try 3-char romaji
            if (i + 3 <= cleaned.length) {
                val tri = cleaned.substring(i, i + 3)
                val mapped = trigraphs[tri]
                if (mapped != null) {
                    sb.append(mapped)
                    i += 3
                    continue
                }
            }

            // Try 2-char romaji
            if (i + 2 <= cleaned.length) {
                val di = cleaned.substring(i, i + 2)
                val mapped = digraphs[di]
                if (mapped != null) {
                    sb.append(mapped)
                    i += 2
                    continue
                }
            }

            // Standalone 'n' (when not followed by vowel or y)
            if (ch == 'n') {
                val next = cleaned.getOrNull(i + 1)
                if (next == null || (next !in vowels && next != 'y')) {
                    sb.append('ん')
                    i++
                    continue
                }
            }

            // Single vowel
            val mono = monographs[ch]
            if (mono != null) {
                sb.append(mono)
                i++
                continue
            }

            // Fallback: preserve character
            sb.append(ch)
            i++
        }
        return sb.toString()
    }

    /**
     * Normalizes kana for forgiving reading comparison:
     * - converts katakana to hiragana
     * - strips spaces and punctuation
     * - folds particle equivalents (は→わ, へ→え, を→お)
     * - folds ぢ→じ, づ→ず
     */
    fun normalizeForComparison(kanaOrRomaji: String): String {
        val hira = toHiragana(kanaOrRomaji)
        return buildString {
            for (ch in hira) {
                when (ch) {
                    'は' -> append('わ')
                    'へ' -> append('え')
                    'を' -> append('お')
                    'ぢ' -> append('じ')
                    'づ' -> append('ず')
                    else -> if (ch in '\u3041'..'\u3096' || ch == 'ー') append(ch)
                }
            }
        }
    }

    fun isReadingMatch(userRomajiOrKana: String, expectedHiragana: String): Boolean {
        val userNorm = normalizeForComparison(userRomajiOrKana)
        val expectedNorm = normalizeForComparison(expectedHiragana)
        if (userNorm.isBlank() || expectedNorm.isBlank()) return false
        if (userNorm == expectedNorm) return true
        // Also accept common long-vowel "oo" vs "ou" / "ee" vs "ei" simplification
        val userLoose = userNorm.replace("おお", "おう").replace("ええ", "えい")
        val expectedLoose = expectedNorm.replace("おお", "おう").replace("ええ", "えい")
        return userLoose == expectedLoose
    }
}
