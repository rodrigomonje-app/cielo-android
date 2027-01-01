package com.kylecorry.trail_sense.settings

import android.content.Context
import com.kylecorry.andromeda.core.cache.DependencyRegistry
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.shared.sensors.SensorService
import com.kylecorry.trail_sense.tools.tools.infrastructure.Tool
import com.kylecorry.trail_sense.tools.tools.infrastructure.ToolCategory
import com.kylecorry.trail_sense.tools.tools.infrastructure.ToolRegistration
import com.kylecorry.trail_sense.tools.tools.infrastructure.Tools

object SettingsToolRegistration : ToolRegistration {
    override fun getTool(context: Context): Tool {
        return Tool(
            Tools.SETTINGS,
            context.getString(R.string.settings),
            R.drawable.ic_settings,
            R.id.action_settings,
            ToolCategory.Other,
            additionalNavigationIds = listOf(
                R.id.astronomySettingsFragment,
                R.id.augmentedRealitySettingsFragment,
                R.id.privacySettingsFragment,
                R.id.sensorSettingsFragment,
                R.id.licenseFragment,
                R.id.calibrateCompassFragment,
                R.id.calibrateAltimeterFragment,
                R.id.calibrateGPSFragment,
                R.id.cameraSettingsFragment,
                R.id.themeSettingsFragment
            ),
            initialize = {
                DependencyRegistry.addSingleton(SensorService(it))
            }
        )
    }

    const val SERVICE_AUTO_BACKUP = "settings-service-auto-backup"
    const val SERVICE_WIDGET_UPDATER = "settings-service-widget-updater"

    const val BROADCAST_UPDATE_IN_APP_WIDGET = "settings-broadcast-update-in-app-widget"
}
