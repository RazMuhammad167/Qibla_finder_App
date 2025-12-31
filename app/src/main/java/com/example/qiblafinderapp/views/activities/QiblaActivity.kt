package com.example.qiblafinderapp.views.activities

import android.Manifest.*
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.view.animation.Animation
import android.view.animation.RotateAnimation
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.qiblafinderapp.R
import com.example.qiblafinderapp.utils.QiblaCompass
import java.util.jar.Manifest
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

class QiblaActivity : AppCompatActivity() {

    private val TAG = "QiblaDirectionActivity"
    private lateinit var compass: QiblaCompass
    private lateinit var qiblaDirectionImageView: ImageView
    private var currentAzimuth = 0f
    private lateinit var topTextView: TextView
    private lateinit var bottomTextView: TextView

    // Kaaba coordinates
    private var yourCurrentLatitude = 0.0
    private var yourCurrentLongitude = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_qibla)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        qiblaDirectionImageView = findViewById(R.id.qiblaDirectionImageView)
        topTextView = findViewById(R.id.textUp)
        bottomTextView = findViewById(R.id.textDown)
        qiblaDirectionImageView.visibility = View.GONE

        setupCompass()
        fetchLocation()
    }

    private fun setupCompass() {
        compass = QiblaCompass(this)
        val cl = object : QiblaCompass.CompassListener {
            override fun onNewAzimuth(azimuth: Float) {
                adjustDialImage(azimuth)
                adjustArrowDirection(azimuth)
                updateTextViews(azimuth)
            }
        }
        compass.setListener(cl)
    }

    private fun adjustDialImage(azimuth: Float) {
        val animation = RotateAnimation(-currentAzimuth, -azimuth, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f)
        currentAzimuth = azimuth
        animation.duration = 500
        animation.repeatCount = 0
        animation.fillAfter = true
        qiblaDirectionImageView.startAnimation(animation)
    }

    private fun adjustArrowDirection(azimuth: Float) {
        val qiblaDirection = calculateQiblaDirection(azimuth)
        val animation = RotateAnimation(-(currentAzimuth) + qiblaDirection, -azimuth, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f)
        currentAzimuth = azimuth
        animation.duration = 500
        animation.repeatCount = 0
        animation.fillAfter = true
        qiblaDirectionImageView.startAnimation(animation)
        qiblaDirectionImageView.visibility = View.VISIBLE
    }

    private fun calculateQiblaDirection(azimuth: Float): Float {
        val deltaLongitude = Math.toRadians(kaabaLongitude - yourCurrentLongitude)
        val latitude1 = Math.toRadians(yourCurrentLatitude)
        val latitude2 = Math.toRadians(kaabaLatitude)

        val y = sin(deltaLongitude) * cos(latitude2)
        val x = cos(latitude1) * sin(latitude2) - sin(latitude1) * cos(latitude2) * cos(deltaLongitude)

        var angle = Math.toDegrees(atan2(y, x)).toFloat()
        angle = (angle + 360) % 360
        return angle
    }

    private fun updateTextViews(azimuth: Float) {
        topTextView.text = "Current Azimuth: $azimuth"
        bottomTextView.text = "Qibla Direction: ${calculateQiblaDirection(azimuth)}"
    }

    private fun fetchLocation() {
        if (ContextCompat.checkSelfPermission(this, permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION), REQUEST_LOCATION_PERMISSION)
            return
        }

        val locationManager = getSystemService(Context.LOCATION_SERVICE) as android.location.LocationManager
        val location = locationManager.getLastKnownLocation(android.location.LocationManager.GPS_PROVIDER)
        if (location != null) {
            yourCurrentLatitude = location.latitude
            yourCurrentLongitude = location.longitude
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_LOCATION_PERMISSION && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            fetchLocation()
        }
    }

    companion object {
        // Replace these values with your current location's latitude and longitude
        private const val kaabaLatitude = 21.4225
        private const val kaabaLongitude = 39.8262

        private const val REQUEST_LOCATION_PERMISSION = 1001
    }
}