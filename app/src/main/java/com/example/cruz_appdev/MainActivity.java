package com.example.cruz_appdev;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cruz_appdev.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Only add the fragment on a fresh start. After rotation the
        // FragmentManager restores it, so we must not add it again.
        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fcvStationContainer, new StationListFragment())
                    .commit();
        }
    }
}