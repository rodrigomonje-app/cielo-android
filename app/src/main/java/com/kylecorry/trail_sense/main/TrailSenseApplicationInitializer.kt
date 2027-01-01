package com.kylecorry.trail_sense.main

import android.content.Context
import com.kylecorry.trail_sense.main.automations.Automations
import com.kylecorry.trail_sense.main.errors.SafeMode
import com.kylecorry.trail_sense.settings.migrations.PreferenceMigrator
import com.kylecorry.trail_sense.shared.logging.Logger
import com.kylecorry.trail_sense.tools.tools.infrastructure.Tools
import kotlinx.coroutines.Job

object TrailSenseApplicationInitializer {

    private var automations: Job? = null

    @Synchronized
    fun initialize(context: Context) {
        TrailSenseServiceRegister.setup(context)
        SafeMode.initialize(context)
        getAppService<Logger>().info(TAG, "App started")
        PreferenceMigrator.getInstance().migrate(context)

        val tools = Tools.getTools(context, false)
        if (automations == null) {
            automations = Automations.setup(context, tools)
        }
        tools.forEach {
            it.initialize(context)
        }

        NotificationChannels.createChannels(context)
    }

    private const val TAG = "TrailSenseApplication"

}
