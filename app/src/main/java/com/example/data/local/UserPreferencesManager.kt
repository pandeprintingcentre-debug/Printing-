package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.security.MessageDigest

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pandey_prefs")

enum class AppLanguage(val code: String, val label: String) {
    ENGLISH("en", "EN"),
    HINDI("hi", "हिं")
}

class UserPreferencesManager(private val context: Context) {
    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val ADMIN_PIN_HASH = stringPreferencesKey("admin_pin_hash")
        val ADMIN_PIN_CONFIGURED = booleanPreferencesKey("admin_pin_configured")
        val CUSTOMER_NAME = stringPreferencesKey("last_customer_name")
        val CUSTOMER_MOBILE = stringPreferencesKey("last_customer_mobile")
        val CUSTOMER_ADDRESS = stringPreferencesKey("last_customer_address")
        val CUSTOMER_PINCODE = stringPreferencesKey("last_customer_pincode")
    }

    val languageFlow: Flow<AppLanguage> = context.dataStore.data.map { prefs ->
        if (prefs[Keys.LANGUAGE] == AppLanguage.HINDI.code) AppLanguage.HINDI else AppLanguage.ENGLISH
    }

    val darkModeFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.DARK_MODE] ?: false
    }

    val isAdminPinConfiguredFlow: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.ADMIN_PIN_CONFIGURED] ?: false
    }

    val savedCustomerInfoFlow: Flow<SavedCustomerProfile> = context.dataStore.data.map { prefs ->
        SavedCustomerProfile(
            name = prefs[Keys.CUSTOMER_NAME] ?: "",
            mobile = prefs[Keys.CUSTOMER_MOBILE] ?: "",
            address = prefs[Keys.CUSTOMER_ADDRESS] ?: "",
            cityPincode = prefs[Keys.CUSTOMER_PINCODE] ?: ""
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun toggleLanguage() {
        val current = languageFlow.first()
        setLanguage(if (current == AppLanguage.ENGLISH) AppLanguage.HINDI else AppLanguage.ENGLISH)
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_MODE] = enabled }
    }

    suspend fun verifyOrSetAdminPin(pin: String): Boolean {
        val trimmed = pin.trim()
        if (trimmed.length < 4) return false
        val prefs = context.dataStore.data.first()
        val configured = prefs[Keys.ADMIN_PIN_CONFIGURED] ?: false
        val hashed = sha256(trimmed)
        return if (!configured) {
            // First-time Admin setup: store the admin's chosen secure PIN
            context.dataStore.edit {
                it[Keys.ADMIN_PIN_HASH] = hashed
                it[Keys.ADMIN_PIN_CONFIGURED] = true
            }
            true
        } else {
            prefs[Keys.ADMIN_PIN_HASH] == hashed
        }
    }

    suspend fun changeAdminPin(currentPin: String, newPin: String): Boolean {
        if (newPin.trim().length < 4) return false
        val prefs = context.dataStore.data.first()
        if (prefs[Keys.ADMIN_PIN_HASH] != sha256(currentPin.trim())) return false
        context.dataStore.edit {
            it[Keys.ADMIN_PIN_HASH] = sha256(newPin.trim())
            it[Keys.ADMIN_PIN_CONFIGURED] = true
        }
        return true
    }

    suspend fun saveCustomerProfile(name: String, mobile: String, address: String, cityPincode: String) {
        context.dataStore.edit {
            it[Keys.CUSTOMER_NAME] = name
            it[Keys.CUSTOMER_MOBILE] = mobile
            it[Keys.CUSTOMER_ADDRESS] = address
            it[Keys.CUSTOMER_PINCODE] = cityPincode
        }
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}

data class SavedCustomerProfile(
    val name: String = "",
    val mobile: String = "",
    val address: String = "",
    val cityPincode: String = ""
)
