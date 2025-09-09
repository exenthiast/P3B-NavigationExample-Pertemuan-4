package com.example.navigationexample

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.LayoutInflater
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.navigationexample.databinding.ThirdActivityBinding

class ThirdActivity : AppCompatActivity(){

    lateinit var binding: ThirdActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ThirdActivityBinding.inflate(LayoutInflater)
        setContentView(binding.root)

        with(binding) {
            btnComplete.setOnClickListener {
                var resultIntent = Intent()

                resultIntent.putExtra("new_name", "Sri Mulyani")

                setResult(RESULT_OK, resultIntent)
                finish()
            }
        }
    }
}