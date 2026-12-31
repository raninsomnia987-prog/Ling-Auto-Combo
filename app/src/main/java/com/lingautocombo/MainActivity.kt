package com.lingautocombo

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.view.accessibility.AccessibilityManager
import android.content.Context

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                var active by remember { mutableStateOf(false) }

                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("LING AUTO COMBO")

                        Spacer(Modifier.height(24.dp))

                        Button(onClick = {
                            startActivity(
                                Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                            )
                        }) {
                            Text("START")
                        }

                        Spacer(Modifier.height(12.dp))

                        Button(onClick = {
                            val manager = getSystemService(
                                Context.ACCESSIBILITY_SERVICE
                            ) as AccessibilityManager

                            active = manager
                                .getEnabledAccessibilityServiceList(
                                    android.accessibilityservice.AccessibilityServiceInfo.FEEDBACK_ALL_MASK
                                )
                                .any {
                                    it.resolveInfo.serviceInfo.packageName ==
                                        packageName
                                }
                        }) {
                            Text("CEK STATUS")
                        }

                        Text(
                            if (active) "Status: AKTIF"
                            else "Status: NONAKTIF"
                        )
                    }
                }
            }
        }
    }
}
