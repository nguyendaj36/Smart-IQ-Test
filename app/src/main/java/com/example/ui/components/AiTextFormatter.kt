package com.example.ui.components

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle

/**
 * Cleans accidental LaTeX math tokens (e.g. $\to$, \times, ^\circ) and converts
 * simple Markdown (**bold**, bullet markers) into crisp native Compose AnnotatedString.
 */
object AiTextFormatter {

    private val latexReplacements = listOf(
        Regex("""\\(rightarrow|to|longrightarrow)""") to " → ",
        Regex("""\\(Rightarrow|implies)""") to " ⇒ ",
        Regex("""\\(leftarrow|gets)""") to " ← ",
        Regex("""\\(leftrightarrow|iff)""") to " ↔ ",
        Regex("""\\(times|cdot)""") to "×",
        Regex("""\\div""") to "÷",
        Regex("""\\pm""") to "±",
        Regex("""\\neq""") to "≠",
        Regex("""\\(leq|le)\b""") to "≤",
        Regex("""\\(geq|ge)\b""") to "≥",
        Regex("""\\approx""") to "≈",
        Regex("""\^\\?\{?\\circ\}?""") to "°",
        Regex("""\\(circ|degree)\b""") to "°",
        Regex("""\\neg\b""") to "¬",
        Regex("""\\land\b""") to "∧",
        Regex("""\\lor\b""") to "∨",
        Regex("""\\oplus\b""") to "⊕"
    )

    private val fracRegex = Regex("""\\frac\{([^{}]+)\}\{([^{}]+)\}""")
    private val sqrtRegex = Regex("""\\sqrt\{([^{}]+)\}""")
    private val textWrapperRegex = Regex("""\\text\{([^{}]+)\}""")
    private val sup2Regex = Regex("""\^\{?2\}?""")
    private val sup3Regex = Regex("""\^\{?3\}?""")
    private val bulletStartRegex = Regex("""(?m)^\s*[\*\-]\s+""")
    private val multiSpaceRegex = Regex("""[ \t]{2,}""")

    fun sanitizePlainText(raw: String): String {
        var text = raw
        // Unwrap \text{...}, \frac{a}{b}, \sqrt{x}
        text = textWrapperRegex.replace(text, "$1")
        text = fracRegex.replace(text, "$1/$2")
        text = sqrtRegex.replace(text, "√($1)")

        for ((pattern, replacement) in latexReplacements) {
            text = pattern.replace(text, replacement)
        }

        text = sup2Regex.replace(text, "²")
        text = sup3Regex.replace(text, "³")

        // Remove LaTeX inline/block math delimiters ($, $$) and escaped braces
        text = text.replace("$$", "")
            .replace("$", "")
            .replace("\\(", "")
            .replace("\\)", "")
            .replace("\\[", "")
            .replace("\\]", "")

        // Normalize markdown list markers (* or -) to clean Unicode bullets
        text = bulletStartRegex.replace(text, "• ")
        // Clean up accidental double spaces while preserving newlines
        text = multiSpaceRegex.replace(text, " ")
        return text.trim()
    }

    fun toStyledAnnotatedString(raw: String): AnnotatedString {
        val cleaned = sanitizePlainText(raw)
        val boldPattern = Regex("""\*\*(.+?)\*\*""")
        return buildAnnotatedString {
            var lastIndex = 0
            for (match in boldPattern.findAll(cleaned)) {
                val start = match.range.first
                if (start > lastIndex) {
                    append(cleaned.substring(lastIndex, start).replace("*", ""))
                }
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                    append(match.groupValues[1])
                }
                lastIndex = match.range.last + 1
            }
            if (lastIndex < cleaned.length) {
                append(cleaned.substring(lastIndex).replace("*", ""))
            }
        }
    }
}
