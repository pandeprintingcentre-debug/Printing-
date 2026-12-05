package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.entity.StoreSettingsEntity
import com.example.data.seed.BannerPrintingSeed
import com.example.data.seed.NotebooksBooksSeed
import com.example.data.seed.PhotoFramesSeed
import com.example.data.seed.StationerySeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name matches Pandey Printing Center`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Pandey Printing Center", appName)
    }

    @Test
    fun `catalog contains 200 unique products across 4 categories`() {
        val frames = PhotoFramesSeed.getProducts()
        val stationery = StationerySeed.getProducts()
        val books = NotebooksBooksSeed.getProducts()
        val banners = BannerPrintingSeed.getProducts()

        assertEquals(50, frames.size)
        assertEquals(50, stationery.size)
        assertEquals(50, books.size)
        assertEquals(50, banners.size)

        val all = frames + stationery + books + banners
        assertEquals(200, all.size)
        assertEquals(200, all.map { it.name }.distinct().size)
        assertEquals(200, all.map { it.description }.distinct().size)
        assertEquals(50, banners.map { it.sizeLabel }.distinct().size)
        assertTrue(banners.all { it.sizeLabel.contains("Feet") && it.sizeLabel.contains("Inches") })
    }

    @Test
    fun `default store settings contain no fake bank details and keep bank info private`() {
        val defaults = StoreSettingsEntity()
        assertEquals("", defaults.accountHolderName)
        assertEquals("", defaults.bankName)
        assertEquals("", defaults.accountNumber)
        assertEquals("", defaults.ifscCode)
        assertFalse(defaults.showBankDetailsPublicly)
        assertFalse(defaults.is10MinDeliveryAvailable)
        assertTrue(defaults.is1Hour50KmDeliveryEnabled)
        assertEquals(50, defaults.maxExpressRadiusKm)
        assertTrue(defaults.isAllIndiaDeliveryEnabled)
        assertEquals("9286507062", defaults.businessPhone)
    }
}
