package com.luneta.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.luneta.app.core.DeviceProfile
import com.luneta.app.ui.navigation.LunexiaApp
import com.luneta.app.ui.theme.LunexiaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val isTelevision = DeviceProfile.isTelevision(this)
        setContent {
            LunexiaTheme {
                LunexiaApp(isTelevision = isTelevision)
            }
        }
    }
}
