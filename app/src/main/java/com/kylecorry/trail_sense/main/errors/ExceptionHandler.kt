package com.kylecorry.trail_sense.main.errors

import com.kylecorry.andromeda.alerts.Alerts
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.main.MainActivity
import com.kylecorry.trail_sense.main.getAppService
import com.kylecorry.trail_sense.shared.logging.Logger

object ExceptionHandler {

    fun initialize(activity: MainActivity) {
        val handler = TrailSenseExceptionHandler(activity)
        handler.bind()

        TrailSenseExceptionHandler.error?.let {
            getAppService<Logger>().error("Cielo", it)
            Alerts.dialog(
                activity,
                activity.getString(R.string.error_occurred),
                it,
                cancelText = null
            )
        }

        TrailSenseExceptionHandler.error = null
    }
}
