package com.mozio.mobile.mobilesdkandroidsampleapp

import android.app.Application
import com.mozio.mobile.android.sdk.ui.MozioSDK
import com.mozio.mobile.sdk.api.config.ApiKey
import com.mozio.mobile.sdk.api.config.MozioHttpLogging
import com.mozio.mobile.sdk.api.config.MozioLogLevel
import com.mozio.mobile.sdk.api.config.environment.Environment

class SampleApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        MozioSDK.init(
            application = this,
            environment = Environment.TESTING,
            apiKey = ApiKey("YOUR_MOZIO_API_KEY"),
            // Full requests and responses can hold personal data: debug builds only
            httpLogging = if (BuildConfig.DEBUG) {
                MozioHttpLogging.FULL
            } else {
                MozioHttpLogging.BASIC
            },
            lightColors = sampleLightColorsConfig,
            logHandlers = listOf(SampleLogHandler()),
            // null: the SDK itself writes nothing to Logcat in release builds (SampleLogHandler stands in for your crash reporting)
            consoleLogLevel = if (BuildConfig.DEBUG) {
                MozioLogLevel.DEBUG
            } else {
                null
            },
        )
    }

}
