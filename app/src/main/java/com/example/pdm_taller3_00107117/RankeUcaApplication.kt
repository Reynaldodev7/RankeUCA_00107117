package com.example.pdm_taller3_00107117

import android.app.Application
import com.example.pdm_taller3_00107117.data.AppProvider

class RankeUcaApplication : Application() {
    val appProvider by lazy { AppProvider(this) }
}