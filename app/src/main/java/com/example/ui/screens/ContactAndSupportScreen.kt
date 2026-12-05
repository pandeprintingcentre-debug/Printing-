package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.AppLanguage
import com.example.data.local.entity.StoreSettingsEntity
import com.example.ui.i18n.UiStrings
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DeepBronzeGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.util.IntentHelpers

@Composable
fun ContactAndSupportScreen(
    settings: StoreSettingsEntity,
    language: AppLanguage,
    strings: UiStrings,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(strings.customerSupportTitle, style = MaterialTheme.typography.headlineSmall)

        // Flagship Contact Card
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = ObsidianBlack),
            border = BorderStroke(1.5.dp, BrightGold)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.SupportAgent, contentDescription = null, tint = BrightGold, modifier = Modifier.size(32.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Pandey Printing Center", style = MaterialTheme.typography.titleLarge, color = PureWhite)
                        Text(
                            text = if (language == AppLanguage.HINDI) "विश्वसनीय प्रिंटिंग और गिफ्टिंग पार्टनर" else "Your Trusted Printing, Framing & Stationery Studio",
                            fontSize = 12.sp,
                            color = BrightGold
                        )
                    }
                }

                Surface(
                    color = PureWhite.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Mobile & WhatsApp: ${settings.businessPhone}", color = PureWhite, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.LocationOn, contentDescription = null, tint = BrightGold, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(settings.storeAddress, color = PureWhite.copy(alpha = 0.85f), fontSize = 13.sp)
                        }
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            IntentHelpers.openWhatsAppOrder(
                                context,
                                settings.businessWhatsapp,
                                "Hello Pandey Printing Center, I need customer support / want to place a printing order."
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess, contentColor = PureWhite),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).testTag("contact_whatsapp_btn")
                    ) {
                        Icon(Icons.Filled.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.whatsappOrder, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }

                    Button(
                        onClick = { IntentHelpers.dialBusinessNumber(context, settings.businessPhone) },
                        colors = ButtonDefaults.buttonColors(containerColor = BrightGold, contentColor = ObsidianBlack),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).testTag("contact_call_btn")
                    ) {
                        Icon(Icons.Filled.Call, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.callNow, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }
        }

        // Delivery Policy Card
        SupportInfoCard(
            icon = Icons.Filled.LocalShipping,
            title = if (language == AppLanguage.HINDI) "डिलीवरी और शिपिंग जानकारी" else "Delivery & Shipping Policy",
            body = "• Local Delivery: ₹${settings.localDeliveryCharge} (Free on orders ₹${settings.freeLocalDeliveryThreshold}+), ETA ${settings.estimatedLocalDays}.\n" +
                "• All India Delivery: ${if (settings.isAllIndiaDeliveryEnabled) "Available at ₹${settings.allIndiaDeliveryCharge} (${settings.estimatedAllIndiaDays})" else "Currently paused by Admin"}.\n" +
                "• 10-Min Express (<50 KM): ${if (settings.is10MinDeliveryAvailable && settings.tenMinDeliveryConfirmedByAdmin) "Active & Confirmed (₹${settings.tenMinDeliveryCharge})" else "Enabled only when operationally available & confirmed by Admin"}."
        )

        // Custom Print & Design Support Card
        SupportInfoCard(
            icon = Icons.Filled.Print,
            title = if (language == AppLanguage.HINDI) "कस्टम बैनर और फोटो फ्रेम सहायता" else "Custom Banner & Frame Artwork Help",
            body = "You can upload high-resolution photos or print-ready PDF files directly on any Banner or Custom Photo Frame product page, or send artwork via WhatsApp on 9286507062."
        )

        // Payment Transparency Card
        SupportInfoCard(
            icon = Icons.Filled.VerifiedUser,
            title = if (language == AppLanguage.HINDI) "सुरक्षित भुगतान नीति" else "Payment & Privacy Assurance",
            body = "Supports UPI, Payment QR Code, Bank Transfer (shown only when explicitly enabled by Admin), and Cash on Delivery (when enabled). Always upload your payment screenshot at checkout for instant verification."
        )
    }
}

@Composable
private fun SupportInfoCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    body: String
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = DeepBronzeGold, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleMedium)
            }
            Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
