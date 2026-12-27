package com.ios18honor.app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ios18honor.app.R
import com.ios18honor.app.SettingsManager
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.android.material.slider.Slider

class MainActivity : AppCompatActivity() {

    private lateinit var switchEnabled: SwitchMaterial
    private lateinit var switchIncludeCC: SwitchMaterial
    private lateinit var sliderBlur: Slider
    private lateinit var sliderRadius: Slider

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        SettingsManager.init(this)

        switchEnabled = findViewById(R.id.switch_enabled)
        switchIncludeCC = findViewById(R.id.switch_include_cc)
        sliderBlur = findViewById(R.id.slider_blur)
        sliderRadius = findViewById(R.id.slider_radius)

        switchEnabled.isChecked = SettingsManager.isEnabled(this)
        switchIncludeCC.isChecked = SettingsManager.isIncludeControlCenter(this)
        sliderBlur.value = SettingsManager.getBlurIntensity(this)
        sliderRadius.value = SettingsManager.getCornerRadius(this)

        switchEnabled.setOnCheckedChangeListener { _, isChecked ->
            SettingsManager.setEnabled(this, isChecked)
        }
        switchIncludeCC.setOnCheckedChangeListener { _, isChecked ->
            SettingsManager.setIncludeControlCenter(this, isChecked)
        }
        sliderBlur.addOnSliderChangeListener { _, value, fromUser ->
            if (fromUser) SettingsManager.setBlurIntensity(this, value)
        }
        sliderRadius.addOnSliderChangeListener { _, value, fromUser ->
            if (fromUser) SettingsManager.setCornerRadius(this, value)
        }
    }
}
