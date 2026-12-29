package com.resmaster.overlay

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val launchButton = Button(this).apply {
            text = "Start ResMaster Floating Overlay"
            setOnClickListener { checkOverlayPermissionAndStart() }
        }
        setContentView(launchButton)
    }

    private fun checkOverlayPermissionAndStart() {
        if (!Settings.canDrawOverlays(this)) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivity(intent)
            Toast.makeText(this, "Grant overlay permission to use ResMaster", Toast.LENGTH_SHORT).show()
        } else {
            startService(Intent(this, OverlayService::class.java))
        }
    }
}
