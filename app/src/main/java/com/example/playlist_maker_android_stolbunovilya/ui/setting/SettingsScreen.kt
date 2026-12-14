package com.example.playlist_maker_android_stolbunovilya.ui.setting

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.playlist_maker_android_stolbunovilya.R
import com.example.playlist_maker_android_stolbunovilya.ui.common.PlaylistTopBar

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    val context = LocalContext.current

    // Строки для интентов
    val emailAddress = stringResource(id = R.string.email_address)
    val emailSubject = stringResource(id = R.string.email_subject)
    val emailBody = stringResource(id = R.string.email_body)
    val offerUrl = stringResource(id = R.string.practicum_offer_url)
    val shareAppTitle = stringResource(id = R.string.share_app)
    val shareText = shareAppTitle + "\n" + offerUrl

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        PlaylistTopBar(
            title = stringResource(id = R.string.settings),
            onBack = onBackClick
        )

        // Кнопка "Поделиться приложением"
        SettingsMenuItem(
            title = stringResource(id = R.string.share_app),
            onClick = {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, shareText)
                }
                startIntent(context, shareIntent, shareAppTitle)
            }
        )

        // Кнопка "Написать разработчикам"
        SettingsMenuItem(
            title = stringResource(id = R.string.write_to_support),
            onClick = {
                val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:")
                    putExtra(Intent.EXTRA_EMAIL, arrayOf(emailAddress))
                    putExtra(Intent.EXTRA_SUBJECT, emailSubject)
                    putExtra(Intent.EXTRA_TEXT, emailBody)
                }
                startIntent(context, emailIntent)
            }
        )

        // Кнопка "Пользовательское соглашение"
        SettingsMenuItem(
            title = stringResource(id = R.string.user_agreement),
            onClick = {
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(offerUrl))
                startIntent(context, browserIntent)
            }
        )
    }
}

private fun startIntent(context: Context, intent: Intent, chooserTitle: String? = null) {
    try {
        context.startActivity(
            if (chooserTitle != null) Intent.createChooser(intent, chooserTitle) else intent
        )
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, R.string.no_app_for_action, Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun SettingsMenuItem(title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(61.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, color = Color(0xFF1A1B22), fontSize = 16.sp)
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = Color(0xFFAEAFB4),
            modifier = Modifier.size(24.dp)
        )
    }
}
