package com.example.activitylifecycleinandroid

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text(text = "Activity Lifecycle Demo - Check Logcat (Tag: LIFECYCLE)")
        }
        Log.d("LIFECYCLE", "onCreate called")
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "onDestroy called")
    }
}
