package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.galleryDataStore by preferencesDataStore(name = "zarin_gallery_prefs")

class PreferencesStore(private val context: Context) {

    private object Keys {
        val FAVOURITE_IDS = stringSetPreferencesKey("favourite_ids")
        val LANGUAGE = stringPreferencesKey("language")
        val ENQUIRY_NAME = stringPreferencesKey("enquiry_name")
        val ENQUIRY_PHONE = stringPreferencesKey("enquiry_phone")
        val ENQUIRY_MESSAGE = stringPreferencesKey("enquiry_message")
        val COMMISSION_TYPE = stringPreferencesKey("commission_type")
        val COMMISSION_SIZE = stringPreferencesKey("commission_size")
        val COMMISSION_BUDGET = stringPreferencesKey("commission_budget")
        val COMMISSION_NOTES = stringPreferencesKey("commission_notes")
    }

    val favouriteIds: Flow<Set<String>> = context.galleryDataStore.data.map { prefs ->
        prefs[Keys.FAVOURITE_IDS] ?: setOf("ZG-001", "ZG-004")
    }

    val language: Flow<AppLanguage> = context.galleryDataStore.data.map { prefs ->
        when (prefs[Keys.LANGUAGE]) {
            AppLanguage.UR.name -> AppLanguage.UR
            else -> AppLanguage.EN
        }
    }

    val enquiryDraft: Flow<EnquiryDraft> = context.galleryDataStore.data.map { prefs ->
        EnquiryDraft(
            name = prefs[Keys.ENQUIRY_NAME].orEmpty(),
            phone = prefs[Keys.ENQUIRY_PHONE].orEmpty(),
            message = prefs[Keys.ENQUIRY_MESSAGE].orEmpty()
        )
    }

    val commissionDraft: Flow<CommissionDraft> = context.galleryDataStore.data.map { prefs ->
        CommissionDraft(
            artType = prefs[Keys.COMMISSION_TYPE] ?: "Oil Painting",
            size = prefs[Keys.COMMISSION_SIZE] ?: "36 × 48 in",
            budget = prefs[Keys.COMMISSION_BUDGET] ?: "PKR 150,000 – 300,000",
            notes = prefs[Keys.COMMISSION_NOTES].orEmpty()
        )
    }

    suspend fun toggleFavourite(artworkId: String) {
        context.galleryDataStore.edit { prefs ->
            val current = prefs[Keys.FAVOURITE_IDS] ?: setOf("ZG-001", "ZG-004")
            prefs[Keys.FAVOURITE_IDS] = if (artworkId in current) {
                current - artworkId
            } else {
                current + artworkId
            }
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.galleryDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.name
        }
    }

    suspend fun saveEnquiryDraft(draft: EnquiryDraft) {
        context.galleryDataStore.edit { prefs ->
            prefs[Keys.ENQUIRY_NAME] = draft.name
            prefs[Keys.ENQUIRY_PHONE] = draft.phone
            prefs[Keys.ENQUIRY_MESSAGE] = draft.message
        }
    }

    suspend fun clearEnquiryDraft() {
        context.galleryDataStore.edit { prefs ->
            prefs.remove(Keys.ENQUIRY_NAME)
            prefs.remove(Keys.ENQUIRY_PHONE)
            prefs.remove(Keys.ENQUIRY_MESSAGE)
        }
    }

    suspend fun saveCommissionDraft(draft: CommissionDraft) {
        context.galleryDataStore.edit { prefs ->
            prefs[Keys.COMMISSION_TYPE] = draft.artType
            prefs[Keys.COMMISSION_SIZE] = draft.size
            prefs[Keys.COMMISSION_BUDGET] = draft.budget
            prefs[Keys.COMMISSION_NOTES] = draft.notes
        }
    }

    suspend fun clearCommissionDraft() {
        context.galleryDataStore.edit { prefs ->
            prefs.remove(Keys.COMMISSION_TYPE)
            prefs.remove(Keys.COMMISSION_SIZE)
            prefs.remove(Keys.COMMISSION_BUDGET)
            prefs.remove(Keys.COMMISSION_NOTES)
        }
    }
}
