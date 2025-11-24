package com.example.nsda_project_1

import android.content.Intent
import android.os.Bundle
import android.widget.Adapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.nsda_project_1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var productViewModel: ProductViewModel
    private lateinit var productAdapter: ProductAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        productViewModel = ViewModelProvider(this)[ProductViewModel::class.java]

        // Initialize adapter with empty list
        productAdapter = ProductAdapter(emptyList())

        // Setup RecyclerView
        binding.recyclerview.layoutManager = LinearLayoutManager(this)
        binding.recyclerview.adapter = productAdapter

        // Setup refresh button
        binding.retrybtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Observe LiveData
        productViewModel.products.observe(this) { products ->
            products?.let {
                // Instead of recreating the adapter, update its data
                productAdapter = ProductAdapter(it)
                binding.recyclerview.adapter = productAdapter
            }
        }

    }
}