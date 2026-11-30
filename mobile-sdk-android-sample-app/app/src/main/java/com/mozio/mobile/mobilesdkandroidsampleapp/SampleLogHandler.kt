package com.mozio.mobile.mobilesdkandroidsampleapp

import android.util.Log
import com.mozio.mobile.sdk.api.config.MozioLogHandler
import com.mozio.mobile.sdk.api.config.MozioLogLevel

/**
 * Receives the SDK's warnings and unexpected errors. A real app would forward them to its crash reporting, e.g. as
 * breadcrumbs and non-fatals: this sample writes them to Logcat with its own tag.
 */
class SampleLogHandler : MozioLogHandler {

    // Read once, in MozioSDK.init
    override val minimumLevel: MozioLogLevel = MozioLogLevel.WARN

    override fun log(level: MozioLogLevel, tag: String, message: String) {
        // e.g. your crash reporting's breadcrumbs
        Log.println(level.toLogcatPriority(), LOG_TAG, "$tag: $message")
    }

    // Optional: only unexpected errors, logged at ERROR or above
    override fun record(throwable: Throwable, tag: String, message: String) {
        // e.g. your crash reporting's non-fatals, with tag and message as custom keys
        Log.w(LOG_TAG, "$tag: $message", throwable)
    }

    private fun MozioLogLevel.toLogcatPriority(): Int = when (this) {
        MozioLogLevel.VERBOSE -> Log.VERBOSE
        MozioLogLevel.DEBUG -> Log.DEBUG
        MozioLogLevel.INFO -> Log.INFO
        MozioLogLevel.WARN -> Log.WARN
        MozioLogLevel.ERROR -> Log.ERROR
        MozioLogLevel.ASSERT -> Log.ASSERT
    }

    private companion object {
        const val LOG_TAG = "SampleLogHandler"
    }
}
