package com.example.navigation.screens

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.navigation.R
import com.example.navigation.api.ApiClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PerturbingDataFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_perturbing_data, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up button click listeners
        view.findViewById<android.widget.Button>(R.id.refreshButton).setOnClickListener {
            loadData()
        }

        view.findViewById<android.widget.Button>(R.id.backButton).setOnClickListener {
            findNavController().navigateUp()
        }

        // Load initial data
        loadData()
    }

    private fun loadData() {
        lifecycleScope.launch {
            try {
                // Show loading state
                view?.findViewById<android.widget.ProgressBar>(R.id.imageProgressBar)?.visibility = View.VISIBLE
                view?.findViewById<android.widget.TextView>(R.id.perturbingDataTextView)?.text = getString(R.string.loading_text)

                // Load perturbing data
                val perturbingData = withContext(Dispatchers.IO) {
                    try {
                        val response = ApiClient.apiService.getPerturbingData()
                        if (response.isSuccessful) {
                            response.body()?.getData() ?: "No data available"
                        } else {
                            "Error: ${response.code()} - ${response.message()}"
                        }
                    } catch (e: Exception) {
                        "Error: ${e.message}"
                    }
                }

                // Load cat image
                val catImageUrl = ApiClient.getCatImageUrl()
                
                // Update UI on main thread
                withContext(Dispatchers.Main) {
                    view?.findViewById<android.widget.TextView>(R.id.perturbingDataTextView)?.text = perturbingData
                    
                    // Load image with Glide
                    view?.findViewById<android.widget.ImageView>(R.id.catImageView)?.let { imageView ->
                        Glide.with(this@PerturbingDataFragment)
                            .load(catImageUrl)
                            .diskCacheStrategy(DiskCacheStrategy.NONE)
                            .skipMemoryCache(true)
                            .placeholder(android.R.color.transparent)
                            .error(android.R.color.darker_gray)
                            .into(imageView)
                    }
                    
                    // Hide loading indicator
                    view?.findViewById<android.widget.ProgressBar>(R.id.imageProgressBar)?.visibility = View.GONE
                }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    view?.findViewById<android.widget.TextView>(R.id.perturbingDataTextView)?.text = getString(R.string.error_text)
                    view?.findViewById<android.widget.ProgressBar>(R.id.imageProgressBar)?.visibility = View.GONE
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
