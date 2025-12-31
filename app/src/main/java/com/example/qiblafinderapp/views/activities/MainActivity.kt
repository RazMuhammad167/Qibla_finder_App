package com.example.qiblafinderapp.views.activities


import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.health.connect.datatypes.ExerciseRoute
import android.icu.util.IslamicCalendar
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.view.animation.Animation
import android.view.animation.RotateAnimation
import android.widget.Button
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
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


class MainActivity : AppCompatActivity() {

    lateinit var btnQiblaAct: Button
    lateinit var btnAllahName: Button
    private lateinit var currentTimeTextView: TextView
    private lateinit var currentLocationTextView: TextView
    private lateinit var currentDateTextView: TextView

    private lateinit var locationManager: LocationManager
    private lateinit var locationListener: LocationListener


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnQiblaAct = findViewById(R.id.btnQiblaAct)
        btnAllahName = findViewById(R.id.btnAllahName)
        currentTimeTextView = findViewById(R.id.currentTimeTextView)
        currentLocationTextView = findViewById(R.id.currentLocationTextView)
        currentDateTextView = findViewById(R.id.currentDateTextView)

        btnAllahName.setOnClickListener {
            val intent = Intent(this, AllahNamesActivity::class.java)
            startActivity(intent)
        }

        btnQiblaAct.setOnClickListener {
            val intent = Intent(this, QiblaActivity::class.java)
            startActivity(intent)
        }

        displayCurrentTime(currentTimeTextView)
        displayCurrentDate(currentDateTextView)
        displayCurrentLocation(currentLocationTextView)

        locationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager
        locationListener = object : LocationListener {
            override fun onLocationChanged(location: Location) {
                val currentLocation =
                    "Latitude: ${location.latitude}, Longitude: ${location.longitude}"
                currentLocationTextView.text = currentLocation
            }



            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}

            override fun onProviderEnabled(provider: String) {}

            override fun onProviderDisabled(provider: String) {}
        }

        if (Build.VERSION.SDK_INT < 23 ||
            ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            locationManager.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                0,
                0f,
                locationListener
            )
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION),
                1
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    0,
                    0f,
                    locationListener
                )
            }
        }
    }

    private fun displayCurrentTime(textView: TextView) {
        val currentTime: String = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            val dateFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
            dateFormat.format(Calendar.getInstance().time)
        } else {
            "Time not available"
        }
        textView.text = currentTime
    }

    private fun displayCurrentDate(textView: TextView) {
        val islamicCalendar = IslamicCalendar.getInstance()
        val currentDate: String = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            dateFormat.format(islamicCalendar.time)
        } else {
            "Date not available"
        }
        textView.text = currentDate
    }

    private fun displayCurrentLocation(textView: TextView) {
        // Implement your logic to fetch the current location and display it here
        // For example:
        val currentLocation = "Latitude: xx.xxxxxx, Longitude: xx.xxxxxx"
        textView.text = currentLocation
    }
}