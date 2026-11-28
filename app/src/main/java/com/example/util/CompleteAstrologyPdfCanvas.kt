package com.example.util

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import com.example.data.model.GrahaPosition
import com.example.data.model.RasiInfo
import kotlin.math.cos
import kotlin.math.sin

/**
 * Minimal page sink bridging Android's native [PdfDocument] and JVM Canvas tests.
 */
internal interface PdfPageSink {
    fun beginPage(width: Int, height: Int, pageNumber: Int): Canvas
    fun endPage()
}

internal class AndroidPdfDocumentSink(
    private val document: PdfDocument
) : PdfPageSink {
    private var activePage: PdfDocument.Page? = null

    override fun beginPage(width: Int, height: Int, pageNumber: Int): Canvas {
        val info = PdfDocument.PageInfo.Builder(width, height, pageNumber).create()
        val page = document.startPage(info)
        activePage = page
        return page.canvas
    }

    override fun endPage() {
        activePage?.let { document.finishPage(it) }
        activePage = null
    }
}

/**
 * Editorial Royal Ivory, Celestial Navy & Antique Gold auto-paginating PDF layout engine
 * for [CompleteAstrologyGuidePdfExporter].
 *
 * Handles pixel-accurate text wrapping, automatic page breaks, running headers/footers,
 * and vector astrological infographics (Mandala crest, North Indian D-1/D-9 charts,
 * 4-Pillar Purushartha bars, 12-House SAV bar chart, and Shadbala strength meters).
 */
internal class EditorialPdfWriter(
    private val sink: PdfPageSink,
    private val nativeName: String,
    private val subtitleStamp: String
) {
    companion object {
        const val PAGE_WIDTH = 595
        const val PAGE_HEIGHT = 842
        const val MARGIN = 36f
        const val CONTENT_WIDTH = PAGE_WIDTH - MARGIN * 2f
        const val TOP_START = 62f
        const val BOTTOM_LIMIT = PAGE_HEIGHT - 46f

        val COLOR_IVORY_BG = Color.parseColor("#FDFBF7")
        val COLOR_NAVY = Color.parseColor("#121A3A")
        val COLOR_NAVY_SOFT = Color.parseColor("#1E2A55")
        val COLOR_GOLD = Color.parseColor("#B8860B")
        val COLOR_GOLD_LIGHT = Color.parseColor("#E6C469")
        val COLOR_CARD_BG = Color.parseColor("#F7F2E8")
        val COLOR_CARD_WHITE = Color.parseColor("#FFFFFF")
        val COLOR_BORDER = Color.parseColor("#E2D6BE")
        val COLOR_INK = Color.parseColor("#1E293B")
        val COLOR_MUTED = Color.parseColor("#526074")
        val COLOR_EMERALD = Color.parseColor("#0F766E")
        val COLOR_EMERALD_BG = Color.parseColor("#ECFDF5")
        val COLOR_AMBER = Color.parseColor("#B45309")
        val COLOR_AMBER_BG = Color.parseColor("#FFFBEB")
        val COLOR_INDIGO = Color.parseColor("#4338CA")
        val COLOR_INDIGO_BG = Color.parseColor("#EEF2FF")
        val COLOR_CRIMSON = Color.parseColor("#9F1239")
    }

    private var hasActivePage: Boolean = false
    private var currentCanvas: Canvas? = null
    var pageNumber: Int = 0
        private set
    var cursorY: Float = TOP_START
        private set

    val canvas: Canvas
        get() = currentCanvas ?: error("Call startNewPage() before drawing")

    // Reusable Paints
    val serifBoldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = COLOR_NAVY
        textSize = 13f
        typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
    }
    val headingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = COLOR_NAVY
        textSize = 10.2f
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
    }
    val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = COLOR_INK
        textSize = 8.9f
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
    }
    val bodyBoldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = COLOR_INK
        textSize = 8.9f
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
    }
    val smallMutedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = COLOR_MUTED
        textSize = 8.0f
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
    }
    val sourceItalicPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = COLOR_INDIGO
        textSize = 7.9f
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.ITALIC)
    }
    val monoPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = COLOR_INK
        textSize = 7.8f
        typeface = Typeface.create(Typeface.MONOSPACE, Typeface.NORMAL)
    }

    fun startNewPage(isCover: Boolean = false) {
        finishCurrentPage()
        pageNumber += 1
        val pageCanvas = sink.beginPage(PAGE_WIDTH, PAGE_HEIGHT, pageNumber)
        hasActivePage = true
        currentCanvas = pageCanvas

        // Warm Royal Ivory background
        val bgPaint = Paint().apply { color = COLOR_IVORY_BG }
        pageCanvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), PAGE_HEIGHT.toFloat(), bgPaint)

        if (isCover) {
            cursorY = 0f
        } else {
            drawRunningHeaderAndFooter(pageCanvas)
            cursorY = TOP_START
        }
    }

    fun finishCurrentPage() {
        if (hasActivePage) {
            sink.endPage()
        }
        hasActivePage = false
        currentCanvas = null
    }

    fun ensureSpace(requiredHeight: Float) {
        if (!hasActivePage) {
            startNewPage(isCover = false)
            return
        }
        if (cursorY + requiredHeight > BOTTOM_LIMIT) {
            startNewPage(isCover = false)
        }
    }

    fun advanceY(delta: Float) {
        cursorY += delta
    }

    private fun drawRunningHeaderAndFooter(c: Canvas) {
        val headerLeft = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_NAVY
            textSize = 7.8f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val headerRight = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_MUTED
            textSize = 7.6f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            textAlign = Paint.Align.RIGHT
        }
        val rulePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_GOLD_LIGHT
            strokeWidth = 1f
        }
        c.drawText("COMPLETE ASTROLOGY GUIDE • RULES, MEANINGS & SHASTRA SOURCES", MARGIN, 30f, headerLeft)
        c.drawText(nativeName.take(36), PAGE_WIDTH - MARGIN, 30f, headerRight)
        c.drawLine(MARGIN, 37f, PAGE_WIDTH - MARGIN, 37f, rulePaint)

        // Footer
        c.drawLine(MARGIN, PAGE_HEIGHT - 34f, PAGE_WIDTH - MARGIN, PAGE_HEIGHT - 34f, rulePaint)
        val footerLeft = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_MUTED
            textSize = 7.4f
        }
        val footerRight = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_NAVY
            textSize = 7.8f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textAlign = Paint.Align.RIGHT
        }
        c.drawText(subtitleStamp.take(78), MARGIN, PAGE_HEIGHT - 20f, footerLeft)
        c.drawText("Page $pageNumber", PAGE_WIDTH - MARGIN, PAGE_HEIGHT - 20f, footerRight)
    }

    /**
     * Pixel-accurate word wrap using [Paint.measureText].
     */
    fun wrapText(text: String, paint: Paint, maxWidth: Float): List<String> {
        val cleaned = text.replace("\r", "")
        val result = mutableListOf<String>()
        cleaned.split("\n").forEach { paragraph ->
            val trimmed = paragraph.trim()
            if (trimmed.isEmpty()) {
                if (result.isNotEmpty() && result.last().isNotEmpty()) result.add("")
                return@forEach
            }
            val words = trimmed.split(Regex("\\s+"))
            var line = StringBuilder()
            for (word in words) {
                val candidate = if (line.isEmpty()) word else "$line $word"
                if (paint.measureText(candidate) <= maxWidth) {
                    line = StringBuilder(candidate)
                } else {
                    if (line.isNotEmpty()) {
                        result.add(line.toString())
                        line = StringBuilder()
                    }
                    // Handle single ultra-long token
                    if (paint.measureText(word) <= maxWidth) {
                        line.append(word)
                    } else {
                        var chunk = StringBuilder()
                        for (ch in word) {
                            val test = chunk.toString() + ch
                            if (paint.measureText(test) > maxWidth && chunk.isNotEmpty()) {
                                result.add(chunk.toString())
                                chunk = StringBuilder().append(ch)
                            } else {
                                chunk.append(ch)
                            }
                        }
                        if (chunk.isNotEmpty()) line.append(chunk)
                    }
                }
            }
            if (line.isNotEmpty()) result.add(line.toString())
        }
        return result.ifEmpty { listOf("") }
    }

    /**
     * Draws a full-width Celestial Navy & Gold chapter header strip.
     */
    fun drawChapterBanner(chapterTag: String, title: String, simpleSubtitle: String) {
        val subLines = wrapText(simpleSubtitle, smallMutedPaint, CONTENT_WIDTH - 24f)
        val bannerHeight = 46f + subLines.size * 10.5f
        ensureSpace(bannerHeight + 18f)

        val rect = RectF(MARGIN, cursorY, PAGE_WIDTH - MARGIN, cursorY + bannerHeight)
        val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_NAVY }
        val goldBarPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_GOLD_LIGHT }
        canvas.drawRoundRect(rect, 10f, 10f, fillPaint)
        canvas.drawRect(MARGIN, cursorY + 8f, MARGIN + 5f, cursorY + bannerHeight - 8f, goldBarPaint)

        val tagPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_GOLD_LIGHT
            textSize = 7.6f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 13f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val subPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.parseColor("#D8E0F0")
            textSize = 8.2f
        }

        var ty = cursorY + 15f
        canvas.drawText(chapterTag.uppercase(), MARGIN + 14f, ty, tagPaint)
        ty += 16f
        canvas.drawText(title, MARGIN + 14f, ty, titlePaint)
        ty += 12.5f
        subLines.forEach { ln ->
            canvas.drawText(ln, MARGIN + 14f, ty, subPaint)
            ty += 10.5f
        }
        cursorY += bannerHeight + 10f
    }

    /**
     * Draws a compact subsection heading with an antique gold rule.
     */
    fun drawSubHeader(title: String, badge: String? = null) {
        ensureSpace(26f)
        val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_NAVY
            textSize = 10.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        canvas.drawText(title, MARGIN, cursorY + 11f, p)
        if (!badge.isNullOrBlank()) {
            val bp = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = COLOR_GOLD
                textSize = 8.0f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
                textAlign = Paint.Align.RIGHT
            }
            canvas.drawText(badge, PAGE_WIDTH - MARGIN, cursorY + 11f, bp)
        }
        val lineP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_BORDER
            strokeWidth = 1f
        }
        canvas.drawLine(MARGIN, cursorY + 16f, PAGE_WIDTH - MARGIN, cursorY + 16f, lineP)
        cursorY += 23f
    }

    /**
     * Draws a styled callout card with a colored left accent bar, title, optional badge,
     * arbitrary paragraphs (auto-split cleanly if taller than one page!), and an optional
     * rule/source footer. Zero truncation ever.
     */
    fun drawInfoCard(
        title: String,
        bodyParagraphs: List<String>,
        badge: String? = null,
        highlightLine: String? = null,
        sourceLine: String? = null,
        accentColor: Int = COLOR_GOLD,
        bgColor: Int = COLOR_CARD_WHITE
    ) {
        val innerWidth = CONTENT_WIDTH - 24f
        val titleLines = wrapText(title, headingPaint, innerWidth - (if (badge != null) 90f else 0f))
        val highlightLines = if (!highlightLine.isNullOrBlank()) wrapText(highlightLine, bodyBoldPaint, innerWidth) else emptyList()
        val wrappedBody = bodyParagraphs.flatMapIndexed { idx, para ->
            val lines = wrapText(para, bodyPaint, innerWidth)
            if (idx > 0) listOf("") + lines else lines
        }
        val sourceLines = if (!sourceLine.isNullOrBlank()) wrapText(sourceLine, sourceItalicPaint, innerWidth) else emptyList()

        val lineH = 11.4f
        val estimatedHeight = 14f +
            titleLines.size * 12.5f +
            (if (highlightLines.isNotEmpty()) 4f + highlightLines.size * 11.5f else 0f) +
            4f + wrappedBody.size * lineH +
            (if (sourceLines.isNotEmpty()) 6f + sourceLines.size * 10.2f else 0f) + 10f

        // If the whole card fits on a single page, keep it together cleanly
        if (estimatedHeight <= (BOTTOM_LIMIT - TOP_START)) {
            ensureSpace(estimatedHeight + 7f)
            val rect = RectF(MARGIN, cursorY, PAGE_WIDTH - MARGIN, cursorY + estimatedHeight)
            val fillP = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = bgColor }
            val borderP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                strokeWidth = 0.9f
                color = COLOR_BORDER
            }
            val stripeP = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accentColor }
            canvas.drawRoundRect(rect, 8f, 8f, fillP)
            canvas.drawRoundRect(rect, 8f, 8f, borderP)
            canvas.drawRoundRect(RectF(MARGIN, cursorY, MARGIN + 4.5f, cursorY + estimatedHeight), 4f, 4f, stripeP)

            var y = cursorY + 14f
            if (!badge.isNullOrBlank()) {
                val bp = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    color = accentColor
                    textSize = 7.6f
                    typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
                    textAlign = Paint.Align.RIGHT
                }
                canvas.drawText(badge.take(28), PAGE_WIDTH - MARGIN - 10f, y, bp)
            }
            titleLines.forEach { ln ->
                canvas.drawText(ln, MARGIN + 12f, y, headingPaint)
                y += 12.5f
            }
            if (highlightLines.isNotEmpty()) {
                y += 2f
                val hp = Paint(bodyBoldPaint).apply { color = accentColor }
                highlightLines.forEach { ln ->
                    canvas.drawText(ln, MARGIN + 12f, y, hp)
                    y += 11.5f
                }
            }
            y += 2f
            wrappedBody.forEach { ln ->
                if (ln.isNotEmpty()) {
                    canvas.drawText(ln, MARGIN + 12f, y, bodyPaint)
                }
                y += lineH
            }
            if (sourceLines.isNotEmpty()) {
                y += 3f
                sourceLines.forEach { ln ->
                    canvas.drawText(ln, MARGIN + 12f, y, sourceItalicPaint)
                    y += 10.2f
                }
            }
            cursorY += estimatedHeight + 7f
        } else {
            // Multi-page streaming for extra-long chapters (e.g., full Gemini AI response)
            drawSubHeader(title, badge)
            if (highlightLines.isNotEmpty()) {
                val hp = Paint(bodyBoldPaint).apply { color = accentColor }
                highlightLines.forEach { ln ->
                    ensureSpace(13f)
                    canvas.drawText(ln, MARGIN + 6f, cursorY + 9f, hp)
                    cursorY += 12f
                }
                cursorY += 4f
            }
            wrappedBody.forEach { ln ->
                ensureSpace(13f)
                if (ln.isNotEmpty()) {
                    canvas.drawText(ln, MARGIN + 6f, cursorY + 9f, bodyPaint)
                }
                cursorY += lineH
            }
            if (sourceLines.isNotEmpty()) {
                cursorY += 4f
                sourceLines.forEach { ln ->
                    ensureSpace(12f)
                    canvas.drawText(ln, MARGIN + 6f, cursorY + 9f, sourceItalicPaint)
                    cursorY += 10.5f
                }
            }
            cursorY += 10f
        }
    }

    /**
     * Draws a decorative 12-petal Solar Mandala crest for the Cover Page.
     */
    fun drawMandalaCrest(cx: Float, cy: Float, radius: Float) {
        val goldStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = COLOR_GOLD_LIGHT
            strokeWidth = 1.2f
        }
        val softStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.argb(120, 230, 196, 105)
            strokeWidth = 0.8f
        }
        val fillDot = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = COLOR_GOLD_LIGHT
        }
        canvas.drawCircle(cx, cy, radius, goldStroke)
        canvas.drawCircle(cx, cy, radius * 0.72f, softStroke)
        canvas.drawCircle(cx, cy, radius * 0.34f, goldStroke)
        canvas.drawCircle(cx, cy, 4f, fillDot)

        for (i in 0 until 12) {
            val angle = Math.toRadians(i * 30.0)
            val x1 = cx + (radius * 0.34f * cos(angle)).toFloat()
            val y1 = cy + (radius * 0.34f * sin(angle)).toFloat()
            val x2 = cx + (radius * cos(angle)).toFloat()
            val y2 = cy + (radius * sin(angle)).toFloat()
            canvas.drawLine(x1, y1, x2, y2, softStroke)

            val mx = cx + (radius * 0.86f * cos(angle)).toFloat()
            val my = cy + (radius * 0.86f * sin(angle)).toFloat()
            canvas.drawCircle(mx, my, 2.2f, fillDot)
        }
    }

    /**
     * Draws a crisp Royal Ivory & Antique Gold North Indian Diamond Chart (D-1 or D-9).
     */
    fun drawNorthIndianChart(
        left: Float,
        top: Float,
        boxSize: Float,
        title: String,
        subtitle: String,
        lagnaRasi: RasiInfo,
        houseMap: Map<Int, List<GrahaPosition>>
    ) {
        val tPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_NAVY
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val sPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_MUTED
            textSize = 7.4f
        }
        canvas.drawText(title, left, top + 10f, tPaint)
        canvas.drawText(subtitle, left, top + 20f, sPaint)

        val chartTop = top + 26f
        val right = left + boxSize
        val bottom = chartTop + boxSize
        val cx = (left + right) / 2f
        val cy = (chartTop + bottom) / 2f

        val bgP = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_CARD_BG }
        val lineP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.25f
            color = COLOR_GOLD
        }
        val signP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_EMERALD
            textSize = 7.4f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val grahaP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_NAVY
            textSize = 7.8f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }

        val rect = RectF(left, chartTop, right, bottom)
        canvas.drawRect(rect, bgP)
        canvas.drawRect(rect, lineP)
        canvas.drawLine(left, chartTop, right, bottom, lineP)
        canvas.drawLine(right, chartTop, left, bottom, lineP)
        canvas.drawLine(cx, chartTop, right, cy, lineP)
        canvas.drawLine(right, cy, cx, bottom, lineP)
        canvas.drawLine(cx, bottom, left, cy, lineP)
        canvas.drawLine(left, cy, cx, chartTop, lineP)

        val centers = listOf(
            cx to chartTop + boxSize * 0.24f,
            left + boxSize * 0.25f to chartTop + boxSize * 0.11f,
            left + boxSize * 0.11f to chartTop + boxSize * 0.25f,
            left + boxSize * 0.25f to cy,
            left + boxSize * 0.11f to chartTop + boxSize * 0.75f,
            left + boxSize * 0.25f to chartTop + boxSize * 0.89f,
            cx to chartTop + boxSize * 0.76f,
            left + boxSize * 0.75f to chartTop + boxSize * 0.89f,
            left + boxSize * 0.89f to chartTop + boxSize * 0.75f,
            left + boxSize * 0.75f to cy,
            left + boxSize * 0.89f to chartTop + boxSize * 0.25f,
            left + boxSize * 0.75f to chartTop + boxSize * 0.11f
        )

        centers.forEachIndexed { idx, (hx, hy) ->
            val houseNum = idx + 1
            val rasiNum = ((lagnaRasi.number + idx - 1) % 12) + 1
            val occupants = houseMap[rasiNum].orEmpty()
            canvas.drawText(if (houseNum == 1) "As:$rasiNum" else "$rasiNum", hx, hy - 4f, signP)
            if (occupants.isNotEmpty()) {
                val label = occupants.joinToString(" ") { g ->
                    val r = if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) "R" else ""
                    "${g.shortLabel}$r"
                }
                label.chunked(11).take(2).forEachIndexed { cIdx, part ->
                    canvas.drawText(part, hx, hy + 6f + cIdx * 8.5f, grahaP)
                }
            }
        }
    }

    /**
     * Visual 4-Pillar Purushartha Life-Balance Bar Card (out of 337 SAV bindus).
     */
    fun drawPurusharthaVisualCard(
        dharma: Int,
        artha: Int,
        kama: Int,
        moksha: Int,
        totalBindus: Int
    ) {
        val cardH = 122f
        ensureSpace(cardH + 10f)
        val rect = RectF(MARGIN, cursorY, PAGE_WIDTH - MARGIN, cursorY + cardH)
        canvas.drawRoundRect(rect, 9f, 9f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_CARD_WHITE })
        canvas.drawRoundRect(rect, 9f, 9f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = COLOR_BORDER
            strokeWidth = 1f
        })

        var y = cursorY + 15f
        canvas.drawText("Your 4 Pillars of Life Balance (Purushartha • Total $totalBindus SAV Points)", MARGIN + 12f, y, headingPaint)
        y += 12f
        canvas.drawText(
            "Shows where your chart's natural energy flows strongest across Purpose, Career/Wealth, Relationships, and Inner Peace.",
            MARGIN + 12f,
            y,
            smallMutedPaint
        )
        y += 15f

        val pillars = listOf(
            Triple("Dharma (Purpose & Luck • H1, H5, H9)", dharma, COLOR_INDIGO),
            Triple("Artha (Career & Money • H2, H6, H10)", artha, COLOR_EMERALD),
            Triple("Kama (Love, Ties & Wishes • H3, H7, H11)", kama, COLOR_GOLD),
            Triple("Moksha (Peace, Rest & Wisdom • H4, H8, H12)", moksha, COLOR_AMBER)
        )
        val safeTotal = totalBindus.coerceAtLeast(1)
        val barStartX = MARGIN + 225f
        val barMaxW = CONTENT_WIDTH - 295f

        pillars.forEach { (label, score, pillarColor) ->
            val pct = (score * 100f / safeTotal)
            val fraction = (score / 115f).coerceIn(0.08f, 1f)
            canvas.drawText(label, MARGIN + 12f, y + 8f, bodyBoldPaint)
            // Track
            val track = RectF(barStartX, y, barStartX + barMaxW, y + 10f)
            canvas.drawRoundRect(track, 5f, 5f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_CARD_BG })
            // Fill
            val fill = RectF(barStartX, y, barStartX + barMaxW * fraction, y + 10f)
            canvas.drawRoundRect(fill, 5f, 5f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = pillarColor })
            // Value
            val vp = Paint(bodyBoldPaint).apply {
                color = pillarColor
                textAlign = Paint.Align.RIGHT
            }
            canvas.drawText("$score pts (${pct.toInt()}%)", PAGE_WIDTH - MARGIN - 10f, y + 8.5f, vp)
            y += 19f
        }
        cursorY += cardH + 10f
    }

    /**
     * Visual 12-House Sarvashtakavarga Bar Chart (with 28-point average benchmark line).
     */
    fun drawSavTwelveHouseChart(houseBindus: List<Pair<Int, Int>>) {
        val cardH = 128f
        ensureSpace(cardH + 10f)
        val rect = RectF(MARGIN, cursorY, PAGE_WIDTH - MARGIN, cursorY + cardH)
        canvas.drawRoundRect(rect, 9f, 9f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_CARD_WHITE })
        canvas.drawRoundRect(rect, 9f, 9f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = COLOR_BORDER
            strokeWidth = 1f
        })

        canvas.drawText("12-House Strength Map (Sarvashtakavarga Bindus • Green >=30 Peak, Gold 25–29 Balanced, Amber <25 Care)", MARGIN + 12f, cursorY + 15f, headingPaint)

        if (houseBindus.isEmpty()) {
            canvas.drawText(
                "Sarvashtakavarga (SAV) bindus were not provided by the calculation source (not fabricated).",
                MARGIN + 18f,
                cursorY + 64f,
                smallMutedPaint
            )
            cursorY += cardH + 10f
            return
        }

        val chartLeft = MARGIN + 18f
        val chartRight = PAGE_WIDTH - MARGIN - 14f
        val chartBottom = cursorY + cardH - 26f
        val chartTop = cursorY + 28f
        val maxH = chartBottom - chartTop
        val maxVal = 45f

        // 28-point benchmark line
        val avgY = chartBottom - (28f / maxVal) * maxH
        val avgLineP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = COLOR_MUTED
            strokeWidth = 0.8f
        }
        canvas.drawLine(chartLeft, avgY, chartRight, avgY, avgLineP)
        canvas.drawText("28 avg", chartLeft, avgY - 2f, Paint(smallMutedPaint).apply { textSize = 6.8f })

        val slotW = (chartRight - chartLeft) / 12f
        val barW = slotW * 0.56f

        houseBindus.forEachIndexed { idx, (houseNum, bindus) ->
            val bx = chartLeft + idx * slotW + (slotW - barW) / 2f
            val h = ((bindus.coerceIn(8, 45) / maxVal) * maxH)
            val barColor = when {
                bindus >= 30 -> COLOR_EMERALD
                bindus >= 25 -> COLOR_GOLD
                else -> COLOR_AMBER
            }
            val barRect = RectF(bx, chartBottom - h, bx + barW, chartBottom)
            canvas.drawRoundRect(barRect, 3f, 3f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = barColor })

            val numP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = barColor
                textSize = 7.4f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
                textAlign = Paint.Align.CENTER
            }
            val hLabelP = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = COLOR_NAVY
                textSize = 7.4f
                typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
                textAlign = Paint.Align.CENTER
            }
            val cx = bx + barW / 2f
            canvas.drawText("$bindus", cx, chartBottom - h - 3f, numP)
            canvas.drawText("H$houseNum", cx, chartBottom + 10f, hLabelP)
            canvas.drawText(
                CompleteAstrologyPdfContent.simpleHouseShort(houseNum).substringBefore(" "),
                cx,
                chartBottom + 19f,
                Paint(smallMutedPaint).apply { textSize = 6.2f; textAlign = Paint.Align.CENTER }
            )
        }

        cursorY += cardH + 10f
    }

    /**
     * Visual Planet Strength Profile Card with Shadbala progress bar & plain-English takeaway.
     */
    fun drawPlanetStrengthCard(
        planetName: String,
        simpleRole: String,
        placementLine: String,
        detailLine: String,
        shadbalaPercent: Int,
        shadbalaRupas: String,
        badges: String
    ) {
        val innerW = CONTENT_WIDTH - 24f
        val detailLines = wrapText(detailLine, bodyPaint, innerW)
        val cardH = 56f + detailLines.size * 11f
        ensureSpace(cardH + 6f)

        val accentColor = when {
            shadbalaPercent >= 115 -> COLOR_EMERALD
            shadbalaPercent >= 95 -> COLOR_INDIGO
            else -> COLOR_AMBER
        }
        val rect = RectF(MARGIN, cursorY, PAGE_WIDTH - MARGIN, cursorY + cardH)
        canvas.drawRoundRect(rect, 8f, 8f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_CARD_WHITE })
        canvas.drawRoundRect(rect, 8f, 8f, Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = COLOR_BORDER
            strokeWidth = 0.85f
        })
        canvas.drawRoundRect(RectF(MARGIN, cursorY, MARGIN + 4f, cursorY + cardH), 3f, 3f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accentColor })

        var y = cursorY + 13.5f
        canvas.drawText("$planetName — $simpleRole", MARGIN + 12f, y, headingPaint)

        // Strength meter on right
        val meterRight = PAGE_WIDTH - MARGIN - 10f
        val meterW = 86f
        val meterLeft = meterRight - meterW
        val meterTop = cursorY + 6f
        canvas.drawRoundRect(RectF(meterLeft, meterTop, meterRight, meterTop + 7f), 3.5f, 3.5f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = COLOR_CARD_BG })
        val fillFrac = (shadbalaPercent / 150f).coerceIn(0.10f, 1f)
        canvas.drawRoundRect(RectF(meterLeft, meterTop, meterLeft + meterW * fillFrac, meterTop + 7f), 3.5f, 3.5f, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = accentColor })
        canvas.drawText(
            "$shadbalaPercent% ($shadbalaRupas Rupas)",
            meterRight,
            meterTop + 17f,
            Paint(smallMutedPaint).apply { color = accentColor; textAlign = Paint.Align.RIGHT; typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD) }
        )

        y += 12.5f
        canvas.drawText(placementLine, MARGIN + 12f, y, bodyBoldPaint)
        y += 11f
        if (badges.isNotBlank()) {
            canvas.drawText(badges, MARGIN + 12f, y, sourceItalicPaint)
            y += 11f
        }
        detailLines.forEach { ln ->
            canvas.drawText(ln, MARGIN + 12f, y, bodyPaint)
            y += 11f
        }

        cursorY += cardH + 6f
    }
}
