package com.example.thiadr;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.thiadr.adapter.PlaceAdapter;
import com.example.thiadr.repository.PlaceRepository;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔥 ĐÚNG ID (rvPlace – KHÔNG CÓ s)
        RecyclerView rv = findViewById(R.id.rvPlace);

        rv.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        PlaceAdapter adapter =
                new PlaceAdapter(this, PlaceRepository.getAllPlace());

        rv.setAdapter(adapter);
    }
}
