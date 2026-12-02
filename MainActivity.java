package com.securegallery.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Anti-screenshot
        getWindow().setFlags(
            android.view.WindowManager.LayoutParams.FLAG_SECURE,
            android.view.WindowManager.LayoutParams.FLAG_SECURE
        );

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        setupGallery();
    }

    private void setupGallery() {
        progressBar.setVisibility(View.GONE);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        
        // ✅ Ambil data dari ImageList.java
        GalleryAdapter adapter = new GalleryAdapter(ImageList.IMGUR_URLS, url -> {
            Intent intent = new Intent(MainActivity.this, ImageActivity.class);
            intent.putExtra("IMAGE_URL", url);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }
}
