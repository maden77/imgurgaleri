package com.imgurgallery.app;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class ImageActivity extends AppCompatActivity {
    private ImageView fullImageView;
    private ProgressBar loading;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image);
        getWindow().setFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE, android.view.WindowManager.LayoutParams.FLAG_SECURE);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        String namaGambar = getIntent().getStringExtra("IMAGE_NAME");
        if (namaGambar != null && getSupportActionBar() != null) {
            getSupportActionBar().setTitle(namaGambar);
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        fullImageView = findViewById(R.id.fullImageView);
        loading = findViewById(R.id.loading);
        String imageUrl = getIntent().getStringExtra("IMAGE_URL");
        if (imageUrl != null) {
            loadImage(imageUrl);
        } else {
            Toast.makeText(this, R.string.failed, Toast.LENGTH_SHORT).show();
            finish();
        }
    }
    private void loadImage(String urlStr) {
        loading.setVisibility(View.VISIBLE);
        executor.execute(() -> {
            Bitmap bitmap = null;
            try {
                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setDoInput(true);
                conn.connect();
                InputStream input = conn.getInputStream();
                bitmap = BitmapFactory.decodeStream(input);
                input.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            Bitmap finalBitmap = bitmap;
            runOnUiThread(() -> {
                loading.setVisibility(View.GONE);
                if (finalBitmap != null) {
                    fullImageView.setImageBitmap(finalBitmap);
                } else {
                    Toast.makeText(ImageActivity.this, R.string.failed, Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
