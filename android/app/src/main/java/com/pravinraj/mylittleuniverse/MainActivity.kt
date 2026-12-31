package com.pravinraj.mylittleuniverse

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.browser.customtabs.CustomTabsIntent

class MainActivity : Activity() {
    companion object {
        private const val WEBSITE_URL =
            "https://pravin0raj.github.io/my-little-universe/"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val customTab = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .setToolbarColor(android.graphics.Color.rgb(48, 19, 34))
            .setSecondaryToolbarColor(android.graphics.Color.rgb(25, 13, 23))
            .build()

        try {
            customTab.launchUrl(this, Uri.parse(WEBSITE_URL))
        } catch (_: Exception) {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(WEBSITE_URL)))
        }
        finish()
    }
}
