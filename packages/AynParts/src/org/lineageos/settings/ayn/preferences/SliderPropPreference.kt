/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.ayn.preferences

import android.content.Context
import android.os.SystemProperties
import android.util.AttributeSet
import com.android.settingslib.widget.SliderPreference
import org.lineageos.settings.ayn.R

class SliderPropPreference
@JvmOverloads
constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) :
    SliderPreference(context, attrs, defStyleAttr) {

    private val prop: String? =
        context.obtainStyledAttributes(attrs, R.styleable.PropPreference, defStyleAttr, 0).use {
            it.getString(R.styleable.PropPreference_prop)
        }

    init {
        isPersistent = false
        load(min)
    }

    override fun onSetInitialValue(defaultValue: Any?) = load(defaultValue as? Int ?: min)

    private fun load(default: Int) {
        value = prop?.let { SystemProperties.getInt(it, default) } ?: default
    }

    override fun callChangeListener(newValue: Any?): Boolean =
        super.callChangeListener(newValue).also { allowed ->
            if (allowed) {
                val clamped = (newValue as Int).coerceIn(min, max)
                prop?.let { SystemProperties.set(it, clamped.toString()) }
            }
        }
}
