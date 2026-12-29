package com.example.strictblocker

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val statusText = TextView(this).apply {
            textSize = 18f
            setPadding(50, 100, 50, 50)
        }
        setContentView(statusText)

        val dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val adminComponent = ComponentName(this, MyDeviceAdminReceiver::class.java)

        if (dpm.isDeviceOwnerApp(packageName)) {
            dpm.setUninstallBlocked(adminComponent, packageName, true)
            statusText.text = "सुरक्षा चालू है!\n\nयह ऐप अब Device Owner मोड में है। फैक्ट्री रीसेट के बिना इसे अनइंस्टॉल नहीं किया जा सकता।"
        } else {
            statusText.text = "सुरक्षा अभी चालू नहीं है।\n\nइसे अनइंस्टॉल-प्रूफ़ बनाने के लिए ADB कमांड से Device Owner सेट करें।"
        }
    }
}
