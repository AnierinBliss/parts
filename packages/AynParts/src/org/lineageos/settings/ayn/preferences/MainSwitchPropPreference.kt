/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.ayn.preferences

import android.content.Context
import android.os.SystemProperties
import android.util.AttributeSet
import com.android.settingslib.widget.MainSwitchPreference
import org.lineageos.settings.ayn.R

class MainSwitchPropPreference
@JvmOverloads
constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
    defStyleRes: Int = 0,
) : MainSwitchPreference(context, attrs, defStyleAttr, defStyleRes) {

    private val prop: String? =
        context
            .obtainStyledAttributes(attrs, R.styleable.PropPreference, defStyleAttr, defStyleRes)
            .use { it.getString(R.styleable.PropPreference_prop) }

    init {
        isPersistent = false
        prop?.let { isChecked = SystemProperties.getBoolean(it, false) }
    }

    override fun callChangeListener(newValue: Any?): Boolean =
        super.callChangeListener(newValue).also { allowed ->
            if (allowed) prop?.let { SystemProperties.set(it, newValue.toString()) }
        }
}
