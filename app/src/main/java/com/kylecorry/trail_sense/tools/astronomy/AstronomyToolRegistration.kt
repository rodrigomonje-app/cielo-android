package com.kylecorry.trail_sense.tools.astronomy

import android.content.Context
import com.kylecorry.andromeda.core.cache.DependencyRegistry
import com.kylecorry.trail_sense.R
import com.kylecorry.trail_sense.tools.astronomy.domain.AstronomySubsystem
import com.kylecorry.trail_sense.tools.astronomy.infrastructure.commands.SunriseAlarmCommand
import com.kylecorry.trail_sense.tools.astronomy.infrastructure.commands.SunsetAlarmCommand
import com.kylecorry.trail_sense.tools.astronomy.quickactions.QuickActionNightMode
import com.kylecorry.trail_sense.tools.tools.infrastructure.Tool
import com.kylecorry.trail_sense.tools.tools.infrastructure.ToolCategory
import com.kylecorry.trail_sense.tools.tools.infrastructure.ToolQuickAction
import com.kylecorry.trail_sense.tools.tools.infrastructure.ToolRegistration
import com.kylecorry.trail_sense.tools.tools.infrastructure.Tools

object AstronomyToolRegistration : ToolRegistration {
    override fun getTool(context: Context): Tool {
        return Tool(
            Tools.ASTRONOMY,
            context.getString(R.string.astronomy),
            R.drawable.ic_astronomy,
            R.id.action_astronomy,
            ToolCategory.Time,
            settingsNavAction = R.id.astronomySettingsFragment,
            quickActions = listOf(
                ToolQuickAction(
                    Tools.QUICK_ACTION_NIGHT_MODE,
                    context.getString(R.string.night),
                    ::QuickActionNightMode
                )
            ),
            initialize = {
                DependencyRegistry.addSingleton(AstronomySubsystem.getInstance(it))
            }
        )
    }

    const val BROADCAST_SUNSET_ALERTS_ENABLED = "astronomy-broadcast-sunset-alerts-enabled"
    const val BROADCAST_SUNSET_ALERTS_DISABLED = "astronomy-broadcast-sunset-alerts-disabled"
    const val BROADCAST_SUNSET_ALERTS_STATE_CHANGED =
        "astronomy-broadcast-sunset-alerts-state-changed"

    const val BROADCAST_SUNRISE_ALERTS_ENABLED = "astronomy-broadcast-sunrise-alerts-enabled"
    const val BROADCAST_SUNRISE_ALERTS_DISABLED = "astronomy-broadcast-sunrise-alerts-disabled"
    const val BROADCAST_SUNRISE_ALERTS_STATE_CHANGED =
        "astronomy-broadcast-sunrise-alerts-state-changed"

    const val SERVICE_SUNSET_ALERTS = "astronomy-service-sunset-alerts"
    const val SERVICE_SUNRISE_ALERTS = "astronomy-service-sunrise-alerts"
    const val SERVICE_ASTRONOMY_ALERTS = "astronomy-service-astronomy-alerts"

    const val WIDGET_SUN = "astronomy-widget-sun"
    const val WIDGET_MOON = "astronomy-widget-moon"
    const val WIDGET_SUN_AND_MOON_CHART = "astronomy-widget-sun-and-moon-chart"

    const val NOTIFICATION_CHANNEL_SUNRISE_ALERT = SunriseAlarmCommand.NOTIFICATION_CHANNEL_ID
    const val NOTIFICATION_CHANNEL_SUNSET_ALERT = SunsetAlarmCommand.NOTIFICATION_CHANNEL_ID
    const val NOTIFICATION_CHANNEL_SUNRISE_ALARM = "sunrise-alarm"
    const val NOTIFICATION_CHANNEL_SUNSET_ALARM = "sunset-alarm"
    const val NOTIFICATION_CHANNEL_GROUP_ASTRONOMY = "astronomy"
}
