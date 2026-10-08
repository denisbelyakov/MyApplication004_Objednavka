package com.example.myapplication004_objednavka

import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication004_objednavka.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rgBikes.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbM10 -> binding.ivBike.setImageResource(R.drawable.bike_m10)
                R.id.rbM20 -> binding.ivBike.setImageResource(R.drawable.bike_m20)
                R.id.rbM30 -> binding.ivBike.setImageResource(R.drawable.bike_m30)
            }
        }

        binding.btnOrder.setOnClickListener {
            val selectedId = binding.rgBikes.checkedRadioButtonId
            if (selectedId != -1) {
                val selectedRadioButton = findViewById<RadioButton>(selectedId)
                val bikeName = selectedRadioButton.text.toString()

                var basePrice = when (selectedId) {
                    R.id.rbM10 -> 120000
                    R.id.rbM20 -> 95000
                    R.id.rbM30 -> 75000
                    else -> 0
                }

                val extras = mutableListOf<String>()
                if (binding.cbFork.isChecked) {
                    extras.add(binding.cbFork.text.toString())
                    basePrice += 10000
                }
                if (binding.cbSaddle.isChecked) {
                    extras.add(binding.cbSaddle.text.toString())
                    basePrice += 3000
                }
                if (binding.cbBars.isChecked) {
                    extras.add(binding.cbBars.text.toString())
                    basePrice += 5000
                }

                val extrasText = if (extras.isNotEmpty()) "\nExtras: ${extras.joinToString(", ")}" else ""
                val priceText = "\n" + getString(R.string.price_label, basePrice)
                val summary = "${getString(R.string.summary_title)}\nBike: $bikeName$extrasText$priceText"
                
                binding.tvOrder.text = summary
                Toast.makeText(this, "Ordered: $bikeName", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, R.string.toast_select_bike, Toast.LENGTH_SHORT).show()
            }
        }
    }
}
