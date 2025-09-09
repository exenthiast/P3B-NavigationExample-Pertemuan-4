package com.example.navigationexample

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.ActivityResult
import com.example.navigationexample.databinding.ActivityMainBinding
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val launcherToThirdActivity = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            result ->
        if (result.resultCode == RESULT_OK) {

            val data = result.data

            val nama = data?.getStringExtra("Alfiz Desta")

            binding.greetingTextview.text = "update to second activity ${nama}"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            greetingTextview.text = "Selamat Datang"

            btnNext.setOnClickListener {
                var intentToSecondActivity = Intent(this@MainActivity, SecondActivity::class.java))

                intentToSecondActivity.putExtra("name", "Alfiz Desta")

                startActivity(intentToSecondActivity)
            }
        }

        binding.btnNext.setOnClickListener {
            Toast.makeText(this, "hello", Toast.LENGTH_SHORT).show()
        }

        btnToThird.setOnClickListener {
            val intentToThirdActivity = Intent(this@MainActivity, ThirdActivity::class.java)
            launcherToThirdActivity.launch(intentToThirdActivity)
        }
    }
}