/*
 *     This file is part of Lawnchair Launcher.
 *
 *     Lawnchair Launcher is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU General Public License as published by
 *     the Free Software Foundation, either version 3 of the License, or
 *     (at your option) any later version.
 *
 *     Lawnchair Launcher is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU General Public License for more details.
 *
 *     You should have received a copy of the GNU General Public License
 *     along with Lawnchair Launcher.  If not, see <https://www.gnu.org/licenses/>.
 */

package ch.deletescape.lawnchair.settings.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.android.launcher3.BuildConfig
import com.android.launcher3.R
import com.android.launcher3.Utilities

class AboutFragment : SettingsActivity.BaseFragment() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.lawnchair_about_preferences, rootKey)

        findPreference("pref_restart_launcher")?.setOnPreferenceClickListener {
            activity?.let { Utilities.restartLauncher(it) }
            true
        }

        findPreference("pref_default_launcher")?.setOnPreferenceClickListener {
            activity?.let { requestDefaultLauncher(it) }
            true
        }

        findPreference("pref_version")?.title = "Version: ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})"
    }

    override fun getRecyclerViewLayoutRes(): Int = R.layout.preference_dialog_recyclerview

    private fun requestDefaultLauncher(activity: Activity) {
        try {
            activity.startActivity(Intent("android.settings.HOME_SETTINGS")
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        } catch (ignored: Throwable) {
            try {
                activity.startActivity(Intent(Intent.ACTION_MAIN)
                        .addCategory(Intent.CATEGORY_HOME)
                        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
            } catch (ignoredToo: Throwable) {
            }
        }
    }
}
