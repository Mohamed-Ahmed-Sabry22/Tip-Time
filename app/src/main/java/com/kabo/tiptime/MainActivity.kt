package com.kabo.tiptime

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import com.kabo.tiptime.databinding.ActivityMainBinding
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {

    private var result = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        AppCompatDelegate.setDefaultNightMode(
            AppCompatDelegate.MODE_NIGHT_NO
        )
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        result = savedInstanceState?.getDouble("total") ?: 0.0
        binding.amountText.text = "Amount : $${result}"


        binding.calcBtn.setOnClickListener {
            val cost = binding.textInput.editText?.text.toString().toDouble()

//            if (cost == null) {
//                binding.textInput.error = "Please enter a number"
//                return@setOnClickListener
//            }

            val checkedRB = binding.radioGroub.checkedRadioButtonId
            val tip = when (checkedRB) {
                R.id.amazing -> 0.2
                R.id.good -> 0.18
                R.id.ok -> 0.15
                else -> 0.0
            }

            result = cost * tip


            if (binding.switchBtn.isChecked) result = ceil(result)

            binding.amountText.text = "Amount : $$result"
            Snackbar.make(binding.root ,"Done , Reset Cost ?" , BaseTransientBottomBar.LENGTH_INDEFINITE)
                .setAction("Yes"){
                    binding.textInput.editText?.text?.clear()
                    binding.radioGroub.check(R.id.amazing)
                    binding.switchBtn.isChecked = true
                    binding.amountText.setText("Tip Amount")
                    result=0.0
                }
                .show()
        }

    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total", result)
    }
}

