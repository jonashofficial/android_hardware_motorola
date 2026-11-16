/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.device

import android.os.Bundle
import android.view.MenuItem
import androidx.preference.Preference
import androidx.preference.SwitchPreferenceCompat
import com.android.settingslib.widget.SettingsBasePreferenceFragment

class ActionsPreferenceFragment :
    SettingsBasePreferenceFragment(), Preference.OnPreferenceChangeListener {

    private lateinit var dt2wPreference: SwitchPreferenceCompat
    private lateinit var proximityWakePreference: SwitchPreferenceCompat
    private lateinit var dozeEnablePreference: SwitchPreferenceCompat
    private lateinit var pickUpPreference: SwitchPreferenceCompat
    private lateinit var handwavePreference: SwitchPreferenceCompat
    private lateinit var pocketPreference: SwitchPreferenceCompat
    private lateinit var cameraGesturePreference: SwitchPreferenceCompat

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.actions_panel, rootKey)

        val ctx = requireContext()

        dt2wPreference = findPreference(MotoActionsSettings.DOUBLE_TAP_TO_WAKE_KEY)!!
        dt2wPreference.isChecked = MotoActionsSettings.isDoubleTapToWakeEnabled(ctx)
        dt2wPreference.onPreferenceChangeListener = this

        proximityWakePreference = findPreference(MotoActionsSettings.PROXIMITY_ON_WAKE_KEY)!!
        proximityWakePreference.isChecked = MotoActionsSettings.isProximityOnWakeEnabled(ctx)
        proximityWakePreference.onPreferenceChangeListener = this

        val dozeEnabled = MotoActionsSettings.isDozeEnabled(ctx)
        dozeEnablePreference = findPreference(MotoActionsSettings.DOZE_ENABLE)!!
        dozeEnablePreference.isChecked = dozeEnabled
        dozeEnablePreference.onPreferenceChangeListener = this

        pickUpPreference = findPreference(MotoActionsSettings.GESTURE_PICK_UP_KEY)!!
        pickUpPreference.isEnabled = dozeEnabled

        handwavePreference = findPreference(MotoActionsSettings.GESTURE_IR_WAKEUP_KEY)!!
        handwavePreference.isEnabled = dozeEnabled

        pocketPreference = findPreference(MotoActionsSettings.GESTURE_POCKET_KEY)!!
        pocketPreference.isEnabled = dozeEnabled

        cameraGesturePreference = findPreference(MotoActionsSettings.CAMERA_GESTURE_KEY)!!
        cameraGesturePreference.isChecked = MotoActionsSettings.isCameraGestureEnabled(ctx)
        cameraGesturePreference.onPreferenceChangeListener = this
    }

    override fun onPreferenceChange(preference: Preference, newValue: Any): Boolean {
        val isChecked = newValue as Boolean
        val ctx = requireContext()

        when (preference.key) {
            MotoActionsSettings.DOUBLE_TAP_TO_WAKE_KEY -> {
                MotoActionsSettings.enableDoubleTapToWake(ctx, isChecked)
            }
            MotoActionsSettings.PROXIMITY_ON_WAKE_KEY -> {
                MotoActionsSettings.enableProximityOnWake(ctx, isChecked)
            }
            MotoActionsSettings.DOZE_ENABLE -> {
                MotoActionsSettings.enableDoze(ctx, isChecked)
                pickUpPreference.isEnabled = isChecked
                handwavePreference.isEnabled = isChecked
                pocketPreference.isEnabled = isChecked
            }
            MotoActionsSettings.CAMERA_GESTURE_KEY -> {
                MotoActionsSettings.enableCameraGesture(ctx, isChecked)
            }
        }
        return true
    }

    @Deprecated("Deprecated in Java")
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (item.itemId == android.R.id.home) {
            activity?.onBackPressedDispatcher?.onBackPressed()
            true
        } else {
            false
        }
    }
}
