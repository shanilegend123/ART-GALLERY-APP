package com.example.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.CalendarContract
import android.widget.Toast
import androidx.core.content.FileProvider
import com.example.data.AppLanguage
import com.example.data.Artwork
import com.example.data.CommissionDraft
import com.example.data.EnquiryDraft
import com.example.data.Exhibition
import com.example.data.GalleryData
import java.io.File
import java.net.URLEncoder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object GalleryActions {

    fun openWhatsApp(context: Context, message: String) {
        val phone = GalleryData.galleryInfo.whatsappDigits
        val encoded = URLEncoder.encode(message, "UTF-8")
        val uri = Uri.parse("https://wa.me/$phone?text=$encoded")
        launchIntent(context, Intent(Intent.ACTION_VIEW, uri))
    }

    fun inquireArtwork(context: Context, artwork: Artwork, lang: AppLanguage) {
        val msg = if (lang == AppLanguage.UR) {
            "السلام علیکم زرین گیلری! میں فن پارے \"${artwork.titleUr}\" (${artwork.id}) از ${artwork.artistUr} کے بارے میں معلومات حاصل کرنا چاہتا/چاہتی ہوں۔ قیمت: ${GalleryData.formatPkr(artwork.pricePkr, lang)}"
        } else {
            "Hello Zarin Gallery, I would like to inquire about \"${artwork.titleEn}\" (${artwork.id}) by ${artwork.artistEn}, listed at ${GalleryData.formatPkr(artwork.pricePkr, lang)}. Is it available for viewing?"
        }
        openWhatsApp(context, msg)
    }

    fun requestViewing(context: Context, artwork: Artwork, preferredDay: String, lang: AppLanguage) {
        val msg = if (lang == AppLanguage.UR) {
            "السلام علیکم! میں گیلری میں \"${artwork.titleUr}\" (${artwork.id}) ذاتی طور پر دیکھنا چاہتا/چاہتی ہوں۔ ترجیحی دن/وقت: $preferredDay"
        } else {
            "Hello Zarin Gallery, I would like to book a private viewing for \"${artwork.titleEn}\" (${artwork.id}). Preferred day/time: $preferredDay."
        }
        openWhatsApp(context, msg)
    }

    fun sendEnquiry(context: Context, draft: EnquiryDraft, lang: AppLanguage) {
        val msg = if (lang == AppLanguage.UR) {
            "نام: ${draft.name}\nفون: ${draft.phone}\nپیغام: ${draft.message}"
        } else {
            "Gallery Enquiry\nName: ${draft.name}\nPhone: ${draft.phone}\nMessage: ${draft.message}"
        }
        openWhatsApp(context, msg)
    }

    fun sendCommission(context: Context, draft: CommissionDraft, lang: AppLanguage) {
        val msg = if (lang == AppLanguage.UR) {
            "زرین گیلری کمیشن درخواست\nفن کی قسم: ${draft.artType}\nسائز: ${draft.size}\nبجٹ: ${draft.budget}\nنوٹس: ${draft.notes.ifBlank { "کوئی اضافی نوٹ نہیں" }}"
        } else {
            "Custom Commission Request\nType: ${draft.artType}\nPreferred Size: ${draft.size}\nBudget: ${draft.budget}\nNotes: ${draft.notes.ifBlank { "None provided" }}"
        }
        openWhatsApp(context, msg)
    }

    fun shareShortlist(context: Context, artworks: List<Artwork>, lang: AppLanguage) {
        val lines = artworks.joinToString("\n") {
            "• ${it.title(lang)} (${it.id}) — ${GalleryData.formatPkr(it.pricePkr, lang)}"
        }
        val msg = if (lang == AppLanguage.UR) {
            "زرین گیلری سے میری پسندیدہ فہرست:\n$lines"
        } else {
            "Hello Zarin Gallery, I'd love to discuss my shortlisted artworks:\n$lines"
        }
        openWhatsApp(context, msg)
    }

    fun dialGallery(context: Context) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${GalleryData.galleryInfo.phoneDial}"))
        launchIntent(context, intent)
    }

    fun sendEmail(context: Context, subject: String = "Inquiry — Zarin Gallery") {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:${GalleryData.galleryInfo.email}")
            putExtra(Intent.EXTRA_SUBJECT, subject)
        }
        launchIntent(context, intent)
    }

    fun openUrl(context: Context, url: String) {
        launchIntent(context, Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    fun shareArtwork(context: Context, artwork: Artwork, lang: AppLanguage) {
        val shareText = if (lang == AppLanguage.UR) {
            "${artwork.titleUr} — ${artwork.artistUr}\n${artwork.dimensionsInches} • ${GalleryData.formatPkr(artwork.pricePkr, lang)}\n${GalleryData.galleryInfo.nameUr}، لاہور"
        } else {
            "${artwork.titleEn} by ${artwork.artistEn}\n${artwork.mediumEn} • ${artwork.dimensionsInches}\n${GalleryData.formatPkr(artwork.pricePkr, lang)} • Zarin Gallery, Lahore (${artwork.id})"
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        launchIntent(context, Intent.createChooser(intent, artwork.title(lang)))
    }

    /**
     * Generates a real .ics file for download/sharing AND falls back cleanly to CalendarContract insert.
     */
    fun addExhibitionToCalendar(context: Context, exhibition: Exhibition, lang: AppLanguage) {
        try {
            val sdf = SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
            val startStr = sdf.format(Date(exhibition.startEpochMillis))
            val endStr = sdf.format(Date(exhibition.endEpochMillis))
            val stampStr = sdf.format(Date())

            val icsContent = buildString {
                appendLine("BEGIN:VCALENDAR")
                appendLine("VERSION:2.0")
                appendLine("PRODID:-//Zarin Gallery//Lahore//EN")
                appendLine("CALSCALE:GREGORIAN")
                appendLine("BEGIN:VEVENT")
                appendLine("UID:${exhibition.id}@zaringallery.pk")
                appendLine("DTSTAMP:$stampStr")
                appendLine("DTSTART:$startStr")
                appendLine("DTEND:$endStr")
                appendLine("SUMMARY:${exhibition.titleEn} — Zarin Gallery")
                appendLine("LOCATION:${exhibition.venueEn}")
                appendLine("DESCRIPTION:${exhibition.descriptionEn}")
                appendLine("END:VEVENT")
                appendLine("END:VCALENDAR")
            }

            val dir = File(context.cacheDir, "calendar").apply { mkdirs() }
            val icsFile = File(dir, "${exhibition.id.lowercase()}_zarin_gallery.ics")
            icsFile.writeText(icsContent)

            val calendarIntent = Intent(Intent.ACTION_INSERT).apply {
                data = CalendarContract.Events.CONTENT_URI
                putExtra(CalendarContract.Events.TITLE, "${exhibition.title(lang)} — ${GalleryData.galleryInfo.name(lang)}")
                putExtra(CalendarContract.Events.EVENT_LOCATION, exhibition.venue(lang))
                putExtra(CalendarContract.Events.DESCRIPTION, exhibition.description(lang))
                putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, exhibition.startEpochMillis)
                putExtra(CalendarContract.EXTRA_EVENT_END_TIME, exhibition.endEpochMillis)
            }

            if (calendarIntent.resolveActivity(context.packageManager) != null) {
                context.startActivity(calendarIntent)
            } else {
                val uri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    icsFile
                )
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/calendar"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                context.startActivity(Intent.createChooser(shareIntent, exhibition.title(lang)))
            }
        } catch (e: Exception) {
            Toast.makeText(
                context,
                if (lang == AppLanguage.UR) "کیلنڈر کھولنے میں مسئلہ پیش آیا" else "Unable to open calendar app",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun launchIntent(context: Context, intent: Intent) {
        try {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(context, "No compatible app available", Toast.LENGTH_SHORT).show()
        }
    }
}
