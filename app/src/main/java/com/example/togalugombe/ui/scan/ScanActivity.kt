package com.example.togalugombe.ui.scan

import android.Manifest
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.togalugombe.R
import com.example.togalugombe.data.SampleData
import com.example.togalugombe.databinding.ActivityScanBinding
import com.example.togalugombe.ui.BaseActivity

class ScanActivity : BaseActivity() {

    private lateinit var binding: ActivityScanBinding
    private val CAMERA_PERMISSION_CODE = 101
    private val CAMERA_REQUEST_CODE = 100
    private var scanAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        binding.btnScan.setOnClickListener {
            checkPermissionAndOpenCamera()
        }
    }

    private fun checkPermissionAndOpenCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            openCamera()
        } else {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), CAMERA_PERMISSION_CODE)
        }
    }

    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        @Suppress("DEPRECATION")
        startActivityForResult(intent, CAMERA_REQUEST_CODE)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera()
            } else {
                Toast.makeText(this, getString(R.string.camera_permission_denied), Toast.LENGTH_SHORT).show()
            }
        }
    }

    @Suppress("DEPRECATION")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == CAMERA_REQUEST_CODE && resultCode == RESULT_OK) {
            startScanningAnimation()
        }
    }

    private fun startScanningAnimation() {
        binding.resultCard.visibility = View.GONE
        binding.scanningOverlay.visibility = View.VISIBLE
        binding.btnScan.isEnabled = false
        binding.btnScan.text = getString(R.string.scanning)

        // Setup scanning line animation
        val startY = 0f
        val endY = binding.viewScannerFrame.height.toFloat()
        
        scanAnimator = ObjectAnimator.ofFloat(binding.scanLine, "translationY", startY, endY).apply {
            duration = 2000
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.REVERSE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }

        // Simulate AI Processing delay
        Handler(Looper.getMainLooper()).postDelayed({
            stopScanningAnimation()
            showResult()
        }, 4000)
    }

    private fun stopScanningAnimation() {
        scanAnimator?.cancel()
        binding.scanningOverlay.visibility = View.GONE
    }

    private fun showResult() {
        binding.btnScan.isEnabled = true
        binding.btnScan.text = getString(R.string.scan_puppet)
        
        val mockPuppet = SampleData.puppets.random()
        binding.tvScanResultName.text = getString(mockPuppet.nameResId)
        binding.tvScanResultDesc.text = getString(mockPuppet.descriptionResId)
        
        binding.resultCard.visibility = View.VISIBLE
        
        // Add a simple fade-in for the result card
        binding.resultCard.alpha = 0f
        binding.resultCard.animate().alpha(1f).setDuration(500).start()
    }

    override fun onDestroy() {
        scanAnimator?.cancel()
        super.onDestroy()
    }
}
