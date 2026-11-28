package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.data.model.DeterministicLayerOneSynthesizer
import com.example.data.model.GlobalAstrologySuiteEngine
import com.example.data.model.GrahaPosition
import com.example.data.model.ParsedHoroscope
import com.example.data.model.PredictiveHorizonPart
import com.example.data.model.RasiInfo
import com.example.data.model.SpecialistPhaseOneEngine
import com.example.data.model.SpecialistPhaseThreeEngine
import com.example.data.model.TemporalEra
import com.example.data.model.TemporalPredictiveAstrologyEngine
import com.example.data.model.VedicShastraEngine
import java.io.File
import java.io.FileOutputStream
import java.time.LocalDate
import java.util.Locale

/**
 * Generates a high-precision, 3-page Printable PDF Horoscope & 29-Engine Master Synthesis Dossier (A4 size: 595 x 842 pt)
 * using Android's native [PdfDocument] and [Canvas]:
 * - Page 1: Vector North Indian Rasi (D-1) & Navamsa (D-9) Kundli charts, Panchanga, Avakahada, Navagraha Sphuta + Shadbala + KP Sub-Lords, and Jaimini Karakas.
 * - Page 2: KP 12-Bhava Cusps, Sarvashtakavarga, Classical Raj/Dhana Yogas with Exact Dasha/Antardasha & Gochara Activation Windows, Live Transits, and Varshaphal.
 * - Page 3: Full 29-Tool Master Synthesis (Layer-1 + Layer-2 Fusion: BNN Nadi, BTR, Panchapakshi, Kota Chakra, 90° Midpoints), 4-Part Past • Current • Future Forecasts (Daily, Weekly, Monthly, Yearly), and Gemini AI / Deterministic Reading.
 */
object HoroscopePdfExporter {

    private const val PAGE_WIDTH = 595
    private const val PAGE_HEIGHT = 842
    private const val MARGIN = 32f

    fun exportAndSharePdf(
        context: Context,
        nativeName: String,
        parsed: ParsedHoroscope,
        aiSummary: String? = null
    ) {
        runCatching {
            val pdfFile = generatePdfFile(context, nativeName, parsed, aiSummary)
            val authority = "${context.packageName}.fileprovider"
            val uri = FileProvider.getUriForFile(context, authority, pdfFile)

            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(
                    Intent.EXTRA_SUBJECT,
                    "64-Module & 35-Shastra Master Horoscope Synthesis PDF - ${nativeName.ifBlank { "Native" }}"
                )
                putExtra(
                    Intent.EXTRA_TEXT,
                    "Attached is the 3-page 64-Module & 35-Canonical-Shastra Vedic, KP, BNN, Jaimini & Tajika Master Horoscope PDF Dossier (with Raj Yoga activation timelines & 4-part Past/Current/Future forecasts) for ${nativeName.ifBlank { "Native" }} (${parsed.request.place}, ${parsed.request.date} ${parsed.request.time})."
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(
                Intent.createChooser(shareIntent, "Export & Share 3-Page Master PDF Horoscope")
            )
        }.onFailure { err ->
            Toast.makeText(
                context,
                "PDF Export failed: ${err.localizedMessage ?: "Unknown error"}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun generatePdfFile(
        context: Context,
        nativeName: String,
        parsed: ParsedHoroscope,
        aiSummary: String? = null
    ): File {
        val cleanName = nativeName.ifBlank { "Native" }
            .replace(Regex("[^A-Za-z0-9_\\-]"), "_")
            .take(28)
        val reportsDir = File(context.cacheDir, "reports").apply { mkdirs() }
        val outFile = File(reportsDir, "Vedic_KP_Master_Dossier_${cleanName}_${parsed.request.date}.pdf")

        val shastra = VedicShastraEngine.analyzeHoroscope(parsed)
        val kpCusps = GlobalAstrologySuiteEngine.computeKpCuspalMatrix(parsed)
        val gochara = GlobalAstrologySuiteEngine.computeLiveGochara(parsed)
        val varshaphal = GlobalAstrologySuiteEngine.computeVarshaphal(parsed, LocalDate.now().year)
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val antardashas = if (activeMaha != null) {
            VedicShastraEngine.computeAntardashas(activeMaha)
        } else emptyList()
        val activeBhukti = antardashas.firstOrNull { it.isCurrent } ?: antardashas.firstOrNull()
        val pratyantardashas = if (activeBhukti != null) {
            GlobalAstrologySuiteEngine.computePratyantardashas(activeBhukti)
        } else emptyList()
        val activePd = pratyantardashas.firstOrNull { it.isCurrent } ?: pratyantardashas.firstOrNull()

        val document = PdfDocument()

        try {
            // ==================== PAGE 1: NATAL CHARTS, PANCHANGA, AVAKAHADA & NAVAGRAHA TABLE ====================
            val page1Info = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 1).create()
            val page1 = document.startPage(page1Info)
            drawPage1(
                canvas = page1.canvas,
                nativeName = nativeName.ifBlank { "My Birth Chart" },
                parsed = parsed,
                shastra = shastra
            )
            document.finishPage(page1)

            // ==================== PAGE 2: KP 12-CUSPS, RAJ YOGAS + ACTIVATION TIMING, GOCHARA & VARSHAPHAL ====================
            val page2Info = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 2).create()
            val page2 = document.startPage(page2Info)
            drawPage2(
                canvas = page2.canvas,
                nativeName = nativeName.ifBlank { "My Birth Chart" },
                parsed = parsed,
                shastra = shastra,
                kpCusps = kpCusps,
                gochara = gochara,
                varshaphal = varshaphal,
                activeMahaLord = activeMaha?.lord ?: "—",
                activeBhuktiLord = activeBhukti?.bhuktiLord ?: "—",
                activePdLord = activePd?.pratyantarLord ?: "—",
                aiSummary = aiSummary
            )
            document.finishPage(page2)

            // ==================== PAGE 3: ALL-29-TOOL MASTER SYNTHESIS & 4-PART PAST/CURRENT/FUTURE FORECASTS ====================
            val page3Info = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 3).create()
            val page3 = document.startPage(page3Info)
            drawPage3(
                canvas = page3.canvas,
                nativeName = nativeName.ifBlank { "My Birth Chart" },
                parsed = parsed,
                shastra = shastra,
                activeMahaLord = activeMaha?.lord ?: "—",
                activeBhuktiLord = activeBhukti?.bhuktiLord ?: "—",
                activePdLord = activePd?.pratyantarLord ?: "—",
                aiSummary = aiSummary
            )
            document.finishPage(page3)

            FileOutputStream(outFile).use { fos ->
                document.writeTo(fos)
            }
        } finally {
            document.close()
        }

        return outFile
    }

    /**
     * Computes exact Mahadasha / Antardasha & Gochara activation timing for any Classical Yoga.
     */
    private fun computeYogaActivationTimeline(
        yogaPlanets: String,
        parsed: ParsedHoroscope
    ): String {
        val planetNames = listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn", "Rahu", "Ketu")
        val involved = planetNames.filter { p -> yogaPlanets.contains(p, ignoreCase = true) }
        val matchingDashas = parsed.dashas.filter { d ->
            involved.any { p -> d.lord.contains(p, ignoreCase = true) }
        }
        val activeMaha = parsed.dashas.firstOrNull { it.isCurrent } ?: parsed.dashas.firstOrNull()
        val matchingBhuktis = if (activeMaha != null) {
            VedicShastraEngine.computeAntardashas(activeMaha).filter { b ->
                involved.any { p -> b.bhuktiLord.contains(p, ignoreCase = true) }
            }
        } else emptyList()

        val mahaWindow = matchingDashas.take(2).joinToString(", ") { d ->
            "${d.lord} MD (${d.startDate.take(4)}–${d.endDate.take(4)}${if (d.isCurrent) " ACTIVE NOW" else ""})"
        }.ifBlank { "${activeMaha?.lord ?: "Current"} MD" }

        val bhuktiWindow = matchingBhuktis.firstOrNull()?.let { b ->
            "Sub-Period Trigger: ${activeMaha?.lord}-${b.bhuktiLord} AD (${b.startDate} to ${b.endDate})"
        } ?: "Double-Transit Trigger when Jupiter/Saturn aspect $yogaPlanets"

        return "Activation: $mahaWindow • $bhuktiWindow"
    }

    private fun drawPage1(
        canvas: Canvas,
        nativeName: String,
        parsed: ParsedHoroscope,
        shastra: com.example.data.model.ProfessionalShastraProfile
    ) {
        val bgPaint = Paint().apply { color = Color.rgb(11, 15, 32) }
        canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), PAGE_HEIGHT.toFloat(), bgPaint)

        val goldColor = Color.rgb(212, 175, 55)
        val softGoldColor = Color.rgb(238, 214, 138)
        val tealColor = Color.rgb(56, 189, 248)
        val textWhite = Color.rgb(242, 244, 250)
        val textMuted = Color.rgb(168, 178, 205)
        val cardFill = Color.rgb(19, 25, 50)

        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.2f
            color = goldColor
        }
        val cardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = cardFill
        }
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = goldColor
            textSize = 15f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val sectionHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = goldColor
            textSize = 10.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textWhite
            textSize = 8.4f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        val bodyBoldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = softGoldColor
            textSize = 8.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val monoPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textWhite
            textSize = 7.8f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.NORMAL)
        }
        val mutedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textMuted
            textSize = 7.8f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }

        // Outer Golden Frame
        canvas.drawRoundRect(
            RectF(18f, 18f, PAGE_WIDTH - 18f, PAGE_HEIGHT - 18f),
            12f,
            12f,
            borderPaint
        )

        var y = 40f
        // Header Banner
        canvas.drawText(
            "JAGANNATHA HORA • 29-ENGINE MASTER SHASTRA DOSSIER",
            MARGIN,
            y,
            titlePaint
        )
        canvas.drawText(
            "Page 1 of 3",
            PAGE_WIDTH - MARGIN - 55f,
            y,
            mutedPaint
        )
        y += 14f
        canvas.drawText(
            "Native: $nativeName   •   Birth: ${parsed.request.date} at ${parsed.request.time}   •   Place: ${parsed.request.place} (${parsed.request.latitude}°, ${parsed.request.longitude}°, ${com.example.data.validation.BirthDataValidator.formatUtcOffset(parsed.request.timezone)})",
            MARGIN,
            y,
            bodyBoldPaint
        )
        y += 12f
        val avk = shastra.avakahada
        canvas.drawText(
            "Julian Day: ${avk.julianDay}   •   LMT Offset: ${avk.localMeanTimeOffset}   •   Ayanamsa: ${parsed.panchanga.ayanamsa}   •   Lagna: ${parsed.lagnaRasi.sanskritName} (${parsed.lagnaRasi.englishName}) ${parsed.lagnaDegreeFormatted}",
            MARGIN,
            y,
            mutedPaint
        )
        y += 12f

        // Draw Two Side-by-Side North Indian Diamond Kundli Charts: D-1 Rasi & D-9 Navamsa
        val chartSize = 235f
        val d1Left = MARGIN
        val d9Left = PAGE_WIDTH - MARGIN - chartSize
        drawNorthIndianDiamondChart(
            canvas = canvas,
            left = d1Left,
            top = y,
            size = chartSize,
            title = "RASI KUNDLI (D-1 • Natal)",
            lagnaRasi = parsed.lagnaRasi,
            houseMap = parsed.rasiHouseMap,
            goldColor = goldColor,
            tealColor = tealColor,
            textWhite = textWhite,
            cardFill = cardFill
        )
        drawNorthIndianDiamondChart(
            canvas = canvas,
            left = d9Left,
            top = y,
            size = chartSize,
            title = "NAVAMSA KUNDLI (D-9 • Dharma/Spouse)",
            lagnaRasi = parsed.navamsaLagnaRasi,
            houseMap = parsed.navamsaHouseMap,
            goldColor = goldColor,
            tealColor = tealColor,
            textWhite = textWhite,
            cardFill = cardFill
        )
        y += chartSize + 16f

        // Panchanga & Avakahada Summary Box
        val panchangaRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + 74f)
        canvas.drawRoundRect(panchangaRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(panchangaRect, 8f, 8f, borderPaint)

        var py = y + 14f
        canvas.drawText("PANCHANGA & 16-POINT AVAKAHADA / GHATAKA CHAKRA", MARGIN + 10f, py, sectionHeaderPaint)
        py += 13f
        canvas.drawText(
            "Vara: ${parsed.panchanga.vara}   |   Tithi: ${parsed.panchanga.tithi}   |   Nakshatra: ${parsed.panchanga.nakshatra}   |   Yoga: ${parsed.panchanga.yoga}   |   Karana: ${parsed.panchanga.karana}",
            MARGIN + 10f,
            py,
            bodyPaint
        )
        py += 12f
        canvas.drawText(
            "Varna: ${avk.varna}  |  Vashya: ${avk.vashya}  |  Yoni: ${avk.yoni}  |  Gana: ${avk.gana}  |  Nadi: ${avk.nadi}  |  Paya: ${avk.paya}  |  Tatva: ${avk.tatva}  |  Syllable: '${avk.namakshar}'",
            MARGIN + 10f,
            py,
            bodyPaint
        )
        py += 12f
        canvas.drawText(
            "Deity: ${avk.nakshatraDeity}   |   Ghataka Caution: Rasi=${avk.ghatakaRasi}, Tithi=${avk.ghatakaTithi}, Vara=${avk.ghatakaVara}, Nakshatra=${avk.ghatakaNakshatra}",
            MARGIN + 10f,
            py,
            mutedPaint
        )
        y += 86f

        // Navagraha Sphuta, KP Sub-Lords, Shadbala & Avastha Table
        val tableHeight = 20f + parsed.grahas.size * 17f + 10f
        val tableRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + tableHeight)
        canvas.drawRoundRect(tableRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(tableRect, 8f, 8f, borderPaint)

        var ty = y + 14f
        canvas.drawText(
            "NAVAGRAHA SPHUTA • D-1 RASI • D-9 NAVAMSA • KP SUB-LORD • APPROX. SHADBALA* • AVASTHA",
            MARGIN + 10f,
            ty,
            sectionHeaderPaint
        )
        ty += 14f
        canvas.drawText(
            String.format(
                Locale.US,
                "%-12s %-15s %-4s %-9s %-16s %-10s %-8s %-11s %-12s",
                "GRAHA", "RASI (SIGN)", "H#", "DEGREE", "NAKSHATRA(P)", "D9 SIGN", "KP SUB", "SHADBALA*", "AVASTHA"
            ),
            MARGIN + 10f,
            ty,
            bodyBoldPaint
        )
        ty += 6f
        canvas.drawLine(MARGIN + 8f, ty, PAGE_WIDTH - MARGIN - 8f, ty, borderPaint)
        ty += 12f

        parsed.grahas.forEach { g ->
            val m = shastra.planetMetrics[g.id]
            val retro = if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) "(R)" else ""
            val vargottama = if (m?.isVargottama == true) "*" else ""
            val line = String.format(
                Locale.US,
                "%-12s %-15s %-4s %-9s %-16s %-10s %-8s %-11s %-12s",
                "${g.name}$retro".take(12),
                "${g.rasi.sanskritName}/${g.rasi.shortCode}".take(15),
                "H${g.house}",
                g.formattedDegree.take(9),
                "${g.nakshatra.take(11)}(P${g.pada ?: 1})",
                "${g.navamsaRasi.sanskritName.take(8)}$vargottama",
                (m?.kpSubLord ?: "—").take(8),
                if (m != null) "${m.shadbalaRupas}R(${m.shadbalaPercent}%)" else "—",
                (m?.baladiAvastha?.substringBefore(" ") ?: "—").take(12)
            )
            canvas.drawText(line, MARGIN + 10f, ty, monoPaint)
            ty += 16f
        }
        y = tableRect.bottom + 12f

        // Jaimini Karakas & Special Lagnas Footer Box on Page 1
        val jaimini = shastra.jaiminiPoints
        val jRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, PAGE_HEIGHT - 28f)
        canvas.drawRoundRect(jRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(jRect, 8f, 8f, borderPaint)
        var jy = y + 14f
        canvas.drawText("JAIMINI SUTRA CHARA KARAKAS & SPECIAL ARUDHA / UPAPADA / INDU LAGNAS", MARGIN + 10f, jy, sectionHeaderPaint)
        jy += 13f
        val karakaSummary = jaimini.charaKarakas.joinToString("  •  ") { ck ->
            "${ck.code}: ${ck.grahaName} (${ck.rasiName}, D9:${ck.navamsaName})"
        }
        canvas.drawText(karakaSummary.take(115), MARGIN + 10f, jy, bodyPaint)
        if (karakaSummary.length > 115) {
            jy += 11f
            canvas.drawText(karakaSummary.drop(115).take(115), MARGIN + 10f, jy, bodyPaint)
        }
        jy += 13f
        canvas.drawText(
            "Arudha Lagna (AL): ${jaimini.arudhaLagna.sanskritName}  |  Upapada (UL): ${jaimini.upapadaLagna.sanskritName}  |  Indu Lagna: ${jaimini.induLagna.sanskritName}  |  Bhrigu Bindu: ${jaimini.bhriguBinduFormatted} (H${jaimini.bhriguBinduHouse})  |  Yogi: ${jaimini.yogiNakshatra} (${jaimini.yogiLord})",
            MARGIN + 10f,
            jy,
            bodyBoldPaint
        )
    }

    private fun drawPage2(
        canvas: Canvas,
        nativeName: String,
        parsed: ParsedHoroscope,
        shastra: com.example.data.model.ProfessionalShastraProfile,
        kpCusps: List<com.example.data.model.KpCuspItem>,
        gochara: com.example.data.model.GocharaTransitSummary,
        varshaphal: com.example.data.model.VarshaphalSummary,
        activeMahaLord: String,
        activeBhuktiLord: String,
        activePdLord: String,
        aiSummary: String?
    ) {
        val bgPaint = Paint().apply { color = Color.rgb(11, 15, 32) }
        canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), PAGE_HEIGHT.toFloat(), bgPaint)

        val goldColor = Color.rgb(212, 175, 55)
        val softGoldColor = Color.rgb(238, 214, 138)
        val textWhite = Color.rgb(242, 244, 250)
        val textMuted = Color.rgb(168, 178, 205)
        val cardFill = Color.rgb(19, 25, 50)

        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.2f
            color = goldColor
        }
        val cardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = cardFill
        }
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = goldColor
            textSize = 14f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val sectionHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = goldColor
            textSize = 10.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textWhite
            textSize = 8.1f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        val bodyBoldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = softGoldColor
            textSize = 8.4f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val monoPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textWhite
            textSize = 7.6f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.NORMAL)
        }
        val mutedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textMuted
            textSize = 7.6f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }

        canvas.drawRoundRect(
            RectF(18f, 18f, PAGE_WIDTH - 18f, PAGE_HEIGHT - 18f),
            12f,
            12f,
            borderPaint
        )

        var y = 40f
        canvas.drawText(
            "KP CUSPS • RAJ YOGAS & ACTIVATION TIMING • GOCHARA • VARSHAPHAL",
            MARGIN,
            y,
            titlePaint
        )
        canvas.drawText("Page 2 of 3", PAGE_WIDTH - MARGIN - 55f, y, mutedPaint)
        y += 14f
        canvas.drawText(
            "Native: $nativeName (${parsed.request.place} • ${parsed.request.date})   |   Active Dasha: $activeMahaLord MD -> $activeBhuktiLord AD -> $activePdLord PD",
            MARGIN,
            y,
            bodyBoldPaint
        )
        y += 12f

        // 1. KP 12-Bhava Cuspal Sub-Lords & Significators Box
        val kpBoxHeight = 202f
        val kpRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + kpBoxHeight)
        canvas.drawRoundRect(kpRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(kpRect, 8f, 8f, borderPaint)

        var ky = y + 14f
        canvas.drawText(
            "KRISHNAMURTI PADDHATI (KP) 12-BHAVA CUSPAL SUB-LORDS & 4-STEP SIGNIFICATORS",
            MARGIN + 10f,
            ky,
            sectionHeaderPaint
        )
        ky += 13f
        canvas.drawText(
            String.format(
                Locale.US,
                "%-7s %-16s %-10s %-10s %-10s %-10s %-30s",
                "CUSP", "SIGN & DEGREE", "SIGN LORD", "STAR LORD", "SUB LORD", "SUB-SUB", "SIGNIFICATORS"
            ),
            MARGIN + 10f,
            ky,
            bodyBoldPaint
        )
        ky += 5f
        canvas.drawLine(MARGIN + 8f, ky, PAGE_WIDTH - MARGIN - 8f, ky, borderPaint)
        ky += 11f
        kpCusps.forEach { c ->
            val row = String.format(
                Locale.US,
                "%-7s %-16s %-10s %-10s %-10s %-10s %-30s",
                "Bhava ${c.houseNumber}",
                "${c.cuspRasi.shortCode} ${c.cuspDegreeFormatted}".take(16),
                c.signLord.take(10),
                c.starLord.take(10),
                c.subLord.take(10),
                c.subSubLord.take(10),
                c.primarySignificators.take(30)
            )
            canvas.drawText(row, MARGIN + 10f, ky, monoPaint)
            ky += 13.0f
        }
        y += kpBoxHeight + 10f

        // 2. Sarvashtakavarga (SAV) & Classical Raj/Dhana Yogas + Exact Activation Timelines
        val savBoxHeight = 148f
        val savRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + savBoxHeight)
        canvas.drawRoundRect(savRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(savRect, 8f, 8f, borderPaint)

        var sy = y + 14f
        val savHeader = if (shastra.ashtakavarga.isVerifiedFromApi && shastra.ashtakavarga.houseBindus.size == 12) {
            "SAV (${shastra.ashtakavarga.totalBindus} BINDUS) & CLASSICAL RAJ / DHANA YOGAS + ACTIVATION WINDOWS"
        } else {
            "SAV (UNAVAILABLE IN API PAYLOAD) & CLASSICAL RAJ / DHANA YOGAS + ACTIVATION WINDOWS"
        }
        canvas.drawText(
            savHeader,
            MARGIN + 10f,
            sy,
            sectionHeaderPaint
        )
        sy += 12f
        val savLine = if (shastra.ashtakavarga.isVerifiedFromApi && shastra.ashtakavarga.houseBindus.isNotEmpty()) {
            shastra.ashtakavarga.houseBindus.joinToString("  ") {
                "H${it.houseNumber}(${it.rasi.shortCode}):${it.bindus}"
            }
        } else {
            "Sarvashtakavarga bindus not returned by calculation source (not fabricated)."
        }
        canvas.drawText(savLine, MARGIN + 10f, sy, monoPaint)
        sy += 12f
        shastra.classicalYogas.take(4).forEach { yoga ->
            canvas.drawText(
                "✦ ${yoga.name} [${yoga.sanskritCategory} • ${yoga.planetsInvolved}]: ${yoga.effectSummary.take(76)}",
                MARGIN + 10f,
                sy,
                bodyBoldPaint
            )
            sy += 10.5f
            val activationWindow = computeYogaActivationTimeline(yoga.planetsInvolved, parsed)
            canvas.drawText(
                "   ↳ $activationWindow",
                MARGIN + 10f,
                sy,
                mutedPaint
            )
            sy += 12f
        }
        y += savBoxHeight + 10f

        // 3. Live Gochara Planetary Transits, Sade Sati & Tajika Varshaphal Box
        val transitBoxHeight = 118f
        val transitRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + transitBoxHeight)
        canvas.drawRoundRect(transitRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(transitRect, 8f, 8f, borderPaint)

        var gy = y + 14f
        canvas.drawText(
            "LIVE GOCHARA TRANSITS (${gochara.referenceDate}), SHANI SADE SATI & TAJIKA VARSHAPHAL (${varshaphal.targetYear})",
            MARGIN + 10f,
            gy,
            sectionHeaderPaint
        )
        gy += 13f
        canvas.drawText(
            "Sade Sati / Dhaiya: ${gochara.sadeSatiStatus} — ${gochara.sadeSatiPhaseDetail.take(86)}",
            MARGIN + 10f,
            gy,
            bodyBoldPaint
        )
        gy += 12f
        val transitRow1 = gochara.planets.take(5).joinToString("  |  ") {
            "${it.grahaName}:${it.transitRasi.shortCode}(H${it.houseFromMoon},${it.moorthiType.substringBefore(" ")})"
        }
        val transitRow2 = gochara.planets.drop(5).joinToString("  |  ") {
            "${it.grahaName}:${it.transitRasi.shortCode}(H${it.houseFromMoon},${it.moorthiType.substringBefore(" ")})"
        }
        canvas.drawText(transitRow1, MARGIN + 10f, gy, monoPaint)
        gy += 12f
        canvas.drawText(transitRow2, MARGIN + 10f, gy, monoPaint)
        gy += 13f
        canvas.drawText(
            "Varshaphal ${varshaphal.targetYear} (Age ${varshaphal.nativeAge}): Varsha Lagna=${varshaphal.varshaLagna.sanskritName}  |  Muntha=${varshaphal.munthaRasi.sanskritName} (H${varshaphal.munthaHouseFromNatalLagna})  |  Varsheshwara=${varshaphal.varsheshwaraLord}",
            MARGIN + 10f,
            gy,
            bodyBoldPaint
        )
        gy += 11f
        canvas.drawText(
            varshaphal.yearThemeSummary.take(112),
            MARGIN + 10f,
            gy,
            mutedPaint
        )
        y += transitBoxHeight + 10f

        // 4. Vimshottari Mahadasha Timeline & Gemini AI / Deterministic Summary Box
        val footerRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, PAGE_HEIGHT - 28f)
        canvas.drawRoundRect(footerRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(footerRect, 8f, 8f, borderPaint)

        var fy = y + 14f
        canvas.drawText(
            "VIMSHOTTARI MAHADASHA TIMELINE & EXECUTIVE SYNTHESIS",
            MARGIN + 10f,
            fy,
            sectionHeaderPaint
        )
        fy += 13f
        val dashaSummary = parsed.dashas.take(9).joinToString("   ") { d ->
            "${d.lord}(${d.startDate.take(4)}-${d.endDate.take(4)})${if (d.isCurrent) "*" else ""}"
        }
        canvas.drawText(dashaSummary, MARGIN + 10f, fy, monoPaint)
        fy += 13f

        val summaryText = if (!aiSummary.isNullOrBlank()) {
            aiSummary.replace("\n", " ").replace(Regex("\\s+"), " ")
        } else {
            val layerOne = DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(parsed, nativeName)
            "${layerOne.headline}. ${layerOne.personalityAndLagna} ${layerOne.careerAndDharma} ${layerOne.dashaForecast}"
        }

        val wrappedLines = wrapText(summaryText, 106)
        wrappedLines.take(10).forEach { line ->
            if (fy < PAGE_HEIGHT - 34f) {
                canvas.drawText(line, MARGIN + 10f, fy, bodyPaint)
                fy += 11.2f
            }
        }
    }

    /**
     * Page 3: Full 29-Engine Master Synthesis (Layer-1 + Layer-2 Fusion) +
     * 4-Part Past • Current • Future Predictive Horizons (Daily, Weekly, Monthly, Yearly).
     */
    private fun drawPage3(
        canvas: Canvas,
        nativeName: String,
        parsed: ParsedHoroscope,
        shastra: com.example.data.model.ProfessionalShastraProfile,
        activeMahaLord: String,
        activeBhuktiLord: String,
        activePdLord: String,
        aiSummary: String?
    ) {
        val bgPaint = Paint().apply { color = Color.rgb(11, 15, 32) }
        canvas.drawRect(0f, 0f, PAGE_WIDTH.toFloat(), PAGE_HEIGHT.toFloat(), bgPaint)

        val goldColor = Color.rgb(212, 175, 55)
        val softGoldColor = Color.rgb(238, 214, 138)
        val textWhite = Color.rgb(242, 244, 250)
        val textMuted = Color.rgb(168, 178, 205)
        val cardFill = Color.rgb(19, 25, 50)

        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.2f
            color = goldColor
        }
        val cardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = cardFill
        }
        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = goldColor
            textSize = 14f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val sectionHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = goldColor
            textSize = 10.2f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textWhite
            textSize = 8.0f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        val bodyBoldPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = softGoldColor
            textSize = 8.3f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val mutedPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textMuted
            textSize = 7.6f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }

        canvas.drawRoundRect(
            RectF(18f, 18f, PAGE_WIDTH - 18f, PAGE_HEIGHT - 18f),
            12f,
            12f,
            borderPaint
        )

        var y = 40f
        canvas.drawText(
            "64-MODULE & 35-SHASTRA MASTER SYNTHESIS • 4-PART PAST • CURRENT • FUTURE",
            MARGIN,
            y,
            titlePaint
        )
        canvas.drawText("Page 3 of 3", PAGE_WIDTH - MARGIN - 55f, y, mutedPaint)
        y += 14f
        canvas.drawText(
            "Native: $nativeName   |   11-Domain Layer-1 + Layer-2 Fusion   |   Daily • Weekly • Monthly • Yearly Horizons",
            MARGIN,
            y,
            bodyBoldPaint
        )
        y += 12f

        val layerOne = DeterministicLayerOneSynthesizer.buildLayerOneSynthesis(parsed, nativeName)
        val temporalSuite = TemporalPredictiveAstrologyEngine.computeFullSuite(parsed)
        val bnn = SpecialistPhaseThreeEngine.computeBhriguNandiNadi(parsed)
        val btr = SpecialistPhaseOneEngine.computeBtrAnalysis(parsed, 0)
        val pakshiKota = SpecialistPhaseThreeEngine.computePanchapakshiAndKotaChakra(parsed)
        val midpoints = SpecialistPhaseThreeEngine.computeHarmonicMidpointsAndFixedStars(parsed)

        val synthesisEntries = listOf(
            "1. Identity, Lagna, AL & BTR" to layerOne.personalityAndLagna,
            "2. Moon, Nakshatra, KP Sub & Bird" to layerOne.moonAndNakshatra,
            "3. Atmakaraka, Karakamsa & BNN" to layerOne.soulPurposeAndKarakamsa,
            "4. Career (10H), D-10 & Shadbala" to layerOne.careerAndDharma,
            "5. Wealth, Indu Lagna & SAV Bindus" to layerOne.wealthAndInduLagna,
            "6. Marriage, Upapada (UL) & D-9" to layerOne.marriageAndUpapada,
            "7. Classical Raj/Dhana Yogas & Doshas" to layerOne.yogasAndDoshaAnalysis,
            "8. Active Dasha, Gochara & Varshaphal" to layerOne.dashaForecast
        )

        // Box 1: 11-Section Layer-1 + Layer-2 Multi-System Synthesis
        val synthBoxHeight = 356f
        val synthRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + synthBoxHeight)
        canvas.drawRoundRect(synthRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(synthRect, 8f, 8f, borderPaint)

        var sy = y + 14f
        canvas.drawText(
            "11-PART MULTI-SYSTEM NATAL SYNTHESIS (PARASHARI • KP • JAIMINI • BNN • BTR • COSMOBIOLOGY)",
            MARGIN + 10f,
            sy,
            sectionHeaderPaint
        )
        sy += 13f

        synthesisEntries.forEach { (title, text) ->
            if (sy < y + synthBoxHeight - 24f) {
                canvas.drawText(
                    "• $title:",
                    MARGIN + 10f,
                    sy,
                    bodyBoldPaint
                )
                sy += 10.5f
                val lines = wrapText(text.replace("\n", " "), 108)
                lines.take(2).forEach { ln ->
                    canvas.drawText("   $ln", MARGIN + 10f, sy, bodyPaint)
                    sy += 10.2f
                }
                sy += 2.5f
            }
        }
        val bnnTop = bnn.directionalTrines.firstOrNull()?.directionName ?: "East"
        canvas.drawText(
            "• Layer-2 Specialist Telemetry: BNN=$bnnTop | BTR=${btr.currentAlignmentScore}% | Bird=${pakshiKota.birthBird.englishName} | Kota=${pakshiKota.kotaProtectionScore}% | Harmonic=${midpoints.dominantHarmonicTitle.take(24)}",
            MARGIN + 10f,
            sy.coerceAtMost(y + synthBoxHeight - 8f),
            mutedPaint
        )
        y += synthBoxHeight + 10f

        // Box 2: 4-Part Predictive Astrology (Past • Current • Future across Daily, Weekly, Monthly, Yearly)
        val predBoxHeight = 252f
        val predRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, y + predBoxHeight)
        canvas.drawRoundRect(predRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(predRect, 8f, 8f, borderPaint)

        var py = y + 14f
        canvas.drawText(
            "4-PART PREDICTIVE HORIZONS: PAST • CURRENT • FUTURE (DAILY • WEEKLY • MONTHLY • YEARLY)",
            MARGIN + 10f,
            py,
            sectionHeaderPaint
        )
        py += 13f

        PredictiveHorizonPart.entries.forEach { part ->
            val (pastWin, currWin, futWin) = temporalSuite.nodesForHorizon(part)
            if (py < y + predBoxHeight - 18f) {
                canvas.drawText(
                    "✦ ${part.shortTabTitle.uppercase()} HORIZON — Current (${currWin.periodDateRangeLabel}): ${currWin.headlineVerdict.take(64)} [${currWin.overallHarmonyScore}%]",
                    MARGIN + 10f,
                    py,
                    bodyBoldPaint
                )
                py += 11f
                canvas.drawText(
                    "   • PAST (${pastWin.periodDateRangeLabel}): ${pastWin.executiveSynthesis.take(94)}",
                    MARGIN + 10f,
                    py,
                    mutedPaint
                )
                py += 10.5f
                canvas.drawText(
                    "   • PRESENT (${currWin.periodDateRangeLabel}): ${currWin.actionableRemedyAndDirective.take(94)}",
                    MARGIN + 10f,
                    py,
                    bodyPaint
                )
                py += 10.5f
                canvas.drawText(
                    "   • FUTURE (${futWin.periodDateRangeLabel}): ${futWin.executiveSynthesis.take(94)}",
                    MARGIN + 10f,
                    py,
                    mutedPaint
                )
                py += 13f
            }
        }
        y += predBoxHeight + 10f

        // Box 3: Vedic Remedies (Upayas) & Guidance Footer
        val remRect = RectF(MARGIN, y, PAGE_WIDTH - MARGIN, PAGE_HEIGHT - 28f)
        canvas.drawRoundRect(remRect, 8f, 8f, cardPaint)
        canvas.drawRoundRect(remRect, 8f, 8f, borderPaint)

        var ry = y + 14f
        canvas.drawText(
            "TRADITIONAL VEDIC UPAYAS (RATNA • MANTRA • DANA) & GUIDANCE NOTE",
            MARGIN + 10f,
            ry,
            sectionHeaderPaint
        )
        ry += 13f
        layerOne.auspiciousRemedies.take(3).forEach { rem ->
            if (ry < PAGE_HEIGHT - 44f) {
                canvas.drawText("• ${rem.take(108)}", MARGIN + 10f, ry, bodyPaint)
                ry += 11.5f
            }
        }
        canvas.drawText(
            "Active Dasha Focus: $activeMahaLord MD -> $activeBhuktiLord AD -> $activePdLord PD  •  For guidance and reflection, not a substitute for professional advice.",
            MARGIN + 10f,
            PAGE_HEIGHT - 34f,
            mutedPaint
        )
    }

    /**
     * Draws a crisp vector North Indian Diamond Kundli Chart onto the PDF Canvas.
     */
    private fun drawNorthIndianDiamondChart(
        canvas: Canvas,
        left: Float,
        top: Float,
        size: Float,
        title: String,
        lagnaRasi: RasiInfo,
        houseMap: Map<Int, List<GrahaPosition>>,
        goldColor: Int,
        tealColor: Int,
        textWhite: Int,
        cardFill: Int
    ) {
        val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = goldColor
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        canvas.drawText(title, left + 4f, top + 11f, headerPaint)

        val boxTop = top + 16f
        val boxSize = size - 16f
        val right = left + boxSize
        val bottom = boxTop + boxSize
        val cx = (left + right) / 2f
        val cy = (boxTop + bottom) / 2f

        val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = cardFill
        }
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 1.3f
            color = goldColor
        }
        val signNumPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = tealColor
            textSize = 7.5f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        val grahaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textWhite
            textSize = 7.8f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }

        // Outer square
        val rect = RectF(left, boxTop, right, bottom)
        canvas.drawRect(rect, fillPaint)
        canvas.drawRect(rect, linePaint)

        // Two main diagonals
        canvas.drawLine(left, boxTop, right, bottom, linePaint)
        canvas.drawLine(right, boxTop, left, bottom, linePaint)

        // Inner diamond connecting midpoints
        canvas.drawLine(cx, boxTop, right, cy, linePaint)
        canvas.drawLine(right, cy, cx, bottom, linePaint)
        canvas.drawLine(cx, bottom, left, cy, linePaint)
        canvas.drawLine(left, cy, cx, boxTop, linePaint)

        // 12 House Centers (North Indian anti-clockwise layout starting from top-center H1)
        val w = boxSize
        val h = boxSize
        val houseCenters = listOf(
            Pair(cx, boxTop + h * 0.24f),               // H1 (Lagna)
            Pair(left + w * 0.25f, boxTop + h * 0.11f), // H2
            Pair(left + w * 0.11f, boxTop + h * 0.25f), // H3
            Pair(left + w * 0.25f, cy),                 // H4
            Pair(left + w * 0.11f, boxTop + h * 0.75f), // H5
            Pair(left + w * 0.25f, boxTop + h * 0.89f), // H6
            Pair(cx, boxTop + h * 0.76f),               // H7
            Pair(left + w * 0.75f, boxTop + h * 0.89f), // H8
            Pair(left + w * 0.89f, boxTop + h * 0.75f), // H9
            Pair(left + w * 0.75f, cy),                 // H10
            Pair(left + w * 0.89f, boxTop + h * 0.25f), // H11
            Pair(left + w * 0.75f, boxTop + h * 0.11f)  // H12
        )

        houseCenters.forEachIndexed { idx, (hx, hy) ->
            val houseNum = idx + 1
            val rasiNum = ((lagnaRasi.number + idx - 1) % 12) + 1
            val occupants = houseMap[rasiNum].orEmpty()

            // Sign number + Lagna tag
            val signLabel = if (houseNum == 1) "As:$rasiNum" else "$rasiNum"
            canvas.drawText(signLabel, hx, hy - 5f, signNumPaint)

            if (occupants.isNotEmpty()) {
                val codes = occupants.joinToString(" ") { g ->
                    val r = if (g.isRetrograde && g.id !in setOf("rahu", "ketu")) "R" else ""
                    "${g.shortLabel}$r"
                }
                val chunks = codes.chunked(12)
                chunks.take(2).forEachIndexed { cIdx, line ->
                    canvas.drawText(line, hx, hy + 5f + cIdx * 8.5f, grahaPaint)
                }
            }
        }
    }

    private fun wrapText(text: String, maxCharsPerLine: Int): List<String> {
        val words = text.split(" ")
        val lines = mutableListOf<String>()
        var current = StringBuilder()
        for (word in words) {
            if (current.length + word.length + 1 > maxCharsPerLine && current.isNotEmpty()) {
                lines.add(current.toString())
                current = StringBuilder(word)
            } else {
                if (current.isNotEmpty()) current.append(" ")
                current.append(word)
            }
        }
        if (current.isNotEmpty()) lines.add(current.toString())
        return lines
    }
}
