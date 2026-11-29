package app.pwhs.blockads.ui.settings.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import app.pwhs.blockads.R

// Lite build: protection switch plus the ad-blocker screens that used to live on bottom tabs.
@Composable
fun LiteBlockingSection(
    protectionEnabled: Boolean,
    protectionBusy: Boolean,
    onToggleProtection: (Boolean) -> Unit,
    onNavigateToFilterLists: () -> Unit,
    onNavigateToDomainRules: () -> Unit,
    onNavigateToElementRules: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dividerColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.08f)

    Column(modifier = modifier) {
        SectionHeader(
            title = "Ad blocking",
            description = "System-wide protection, filters and blocking rules"
        )
        Spacer(modifier = Modifier.height(10.dp))
        SettingsCard {
            Column {
                SettingsToggleItem(
                    iconPainter = painterResource(R.drawable.ic_shield),
                    iconTint = Color(0xFF16A34A),
                    title = "System-wide protection",
                    subtitle = when {
                        protectionBusy -> "Working…"
                        protectionEnabled -> "On: ads and trackers are blocked in all apps (needed for the firewall)"
                        else -> "Off: only the browser blocks ads"
                    },
                    isChecked = protectionEnabled,
                    onCheckedChange = { if (!protectionBusy) onToggleProtection(it) }
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = dividerColor)
                SettingItem(
                    iconPainter = painterResource(R.drawable.ic_settings_filter_lists),
                    iconTint = Color(0xFF2563EB),
                    title = "Filter lists",
                    desc = "Choose and update ad-blocking filter lists",
                    onClick = onNavigateToFilterLists
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = dividerColor)
                SettingItem(
                    iconPainter = painterResource(R.drawable.ic_crown),
                    iconTint = Color(0xFFDC2626),
                    title = stringResource(R.string.domain_rules_title),
                    desc = "Custom block and allow rules",
                    onClick = onNavigateToDomainRules
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = dividerColor)
                SettingItem(
                    iconPainter = painterResource(R.drawable.ic_browser),
                    iconTint = Color(0xFF7C3AED),
                    title = "Browser element rules",
                    desc = "Elements hidden in the browser",
                    onClick = onNavigateToElementRules
                )
            }
        }
    }
}
