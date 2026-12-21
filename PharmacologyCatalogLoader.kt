package com.example.data.content

import android.content.Context
import com.example.data.db.MedicineCategoryEntity
import com.example.data.db.MedicineEntity
import com.example.data.db.MedicineReferenceEntity
import com.example.data.model.MedicineCategoryCode
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

/**
 * Lightweight, memory-safe loader for the bundled offline 1,736-medicine catalog
 * (`assets/pharmacology/medicines_1000.json`).
 */
object PharmacologyCatalogLoader {

    const val ASSET_PATH = "pharmacology/medicines_1000.json"
    const val REVIEWED_DATE = "2026-12-20"

    fun loadMedicinesFromAssets(context: Context): List<MedicineEntity> {
        val raw = context.assets.open(ASSET_PATH).use { stream ->
            BufferedReader(InputStreamReader(stream, Charsets.UTF_8)).readText()
        }
        return parseMedicinesJson(raw)
    }

    fun parseMedicinesJson(jsonString: String): List<MedicineEntity> {
        val root = JSONObject(jsonString)
        val arr = root.getJSONArray("medicines")
        val out = ArrayList<MedicineEntity>(arr.length())
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            val generic = o.getString("genericName")
            val brands = o.optString("brandNames", "")
            val catCode = o.getString("categoryCode")
            val indEn = o.optString("indicationsEn", "")
            val drugClass = o.optString("drugClass", "")
            val atc = o.optString("atcCode", "")
            val cat = MedicineCategoryCode.fromCode(catCode)
            out.add(
                MedicineEntity(
                    id = o.getString("id"),
                    genericName = generic,
                    brandNames = brands,
                    namePs = o.optString("namePs", "$generic (${cat.labelPs})"),
                    drugClass = drugClass,
                    categoryCode = cat.name,
                    atcCode = atc,
                    routes = o.optString("routes", ""),
                    forms = o.optString("forms", ""),
                    indicationsEn = indEn,
                    indicationsPs = o.optString("indicationsPs", ""),
                    isHighAlert = o.optBoolean("isHighAlert", false),
                    hasBlackBoxWarning = o.optBoolean("hasBlackBoxWarning", false),
                    isCoreDetailed = o.optBoolean("isCoreDetailed", false),
                    legacyDrugId = o.optString("legacyDrugId", ""),
                    searchKeywords = "$generic $brands $drugClass ${cat.labelEn} ${cat.labelPs} $atc $indEn".lowercase()
                )
            )
        }
        return out
    }

    fun buildCategories(): List<MedicineCategoryEntity> =
        MedicineCategoryCode.entries.map { c ->
            MedicineCategoryEntity(
                code = c.name,
                number = c.number,
                labelEn = c.labelEn,
                labelPs = c.labelPs,
                diagramMode = c.diagramMode
            )
        }

    fun buildAuthoritativeReferences(): List<MedicineReferenceEntity> {
        val out = ArrayList<MedicineReferenceEntity>(MedicineCategoryCode.entries.size * 2)
        MedicineCategoryCode.entries.forEach { cat ->
            out.add(
                MedicineReferenceEntity(
                    id = "ref_who_${cat.name}",
                    categoryCode = cat.name,
                    sourceName = "WHO Model List of Essential Medicines (EML)",
                    url = "https://list.essentialmeds.org/",
                    publicationDate = "2023–2025",
                    reviewedDate = REVIEWED_DATE
                )
            )
            val secondary = when (cat) {
                MedicineCategoryCode.VACCINES ->
                    Triple("WHO Immunization & Vaccine Safety", "https://www.who.int/health-topics/vaccines-and-immunization", "2024–2025")
                MedicineCategoryCode.ANTICANCER, MedicineCategoryCode.IMMUNOLOGICAL ->
                    Triple("FDA DailyMed Official Drug Labels", "https://dailymed.nlm.nih.gov/", "2024–2025")
                MedicineCategoryCode.PEDIATRIC, MedicineCategoryCode.OBSTETRIC ->
                    Triple("WHO Pocket Book / BNF for Children Guidance", "https://www.who.int/publications", "2023–2025")
                else ->
                    Triple("FDA DailyMed & MedlinePlus Drug Information", "https://medlineplus.gov/druginformation.html", "2024–2025")
            }
            out.add(
                MedicineReferenceEntity(
                    id = "ref_sec_${cat.name}",
                    categoryCode = cat.name,
                    sourceName = secondary.first,
                    url = secondary.second,
                    publicationDate = secondary.third,
                    reviewedDate = REVIEWED_DATE
                )
            )
        }
        return out
    }
}
