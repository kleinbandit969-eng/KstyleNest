package com.example.kstylenest;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        // Delay for 2 seconds then go to MainActivity
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(intentWith(MainActivity.class));
            finish();
        }, 2000);
    }

    private Intent intentWith(Class<?> activityClass) {
        return new Intent(this, activityClass);
    }
}
