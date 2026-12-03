package com.habittracker.presentation.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyPolicyScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Privacy Policy", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Daymark: Habit Tracker", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Last updated: December 3, 2026", style = MaterialTheme.typography.bodySmall)
            PolicySection(
                title = "Information stored on your device",
                body = "Daymark stores the information you enter, including habit names, descriptions, categories, selected days, reminder times, completion dates, and appearance preferences. Habit and completion records are stored in a local database; appearance preferences are stored on your device. The app does not require an account and, as currently implemented, does not send this information to the developer or a developer-hosted server. It does not include advertising or analytics functionality."
            )
            PolicySection(
                title = "Reminders and notifications",
                body = "If you set a reminder and grant notification permission where required, Daymark schedules it on your device using Android services. A notification may display the habit name. Android notification settings control lock-screen visibility, and Android processes notifications under its own terms and privacy settings."
            )
            PolicySection(
                title = "Sharing and third parties",
                body = "Daymark does not sell or share your habit information with the developer or third parties. Android and Jetpack libraries provide app functionality and local storage. Android services may process data for device features such as notifications and backup under your device and account settings."
            )
            PolicySection(
                title = "Retention and deletion",
                body = "Your data remains in the app's local database while installed. Deleting a habit currently hides it from the active list but does not permanently erase its database record or completion history. Clear app data in Android settings or uninstall the app to remove local data. Android backup is enabled, so Android may back up or restore app data depending on your device, account, and backup settings."
            )
            PolicySection(
                title = "Permissions and sensitive information",
                body = "The app uses notification and alarm-related permissions for reminders and receiving device boot events. It does not request contacts, location, photos, microphone, or camera access in its current manifest. Avoid entering information you do not want stored on your device or included in device backups."
            )
            PolicySection(
                title = "Children",
                body = "Daymark is a general habit-tracking utility and is not designed specifically for children. The app does not knowingly collect personal information from children."
            )
            PolicySection(
                title = "Changes and contact",
                body = "If data practices change, this policy will be updated and published at the privacy-policy URL on the Google Play listing. For privacy questions, contact the developer using the support email shown on that listing."
            )
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun PolicySection(title: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        Text(body, style = MaterialTheme.typography.bodyMedium)
    }
}