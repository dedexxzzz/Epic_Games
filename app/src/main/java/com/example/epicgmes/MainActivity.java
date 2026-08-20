package com.example.epicgmes;

import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Arrays;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewPager2 viewPager = findViewById(R.id.viewPagerJogos);

        ImageAdapter adapter = new ImageAdapter(
                Arrays.asList(
                        R.drawable.battlefield,
                        R.drawable.phantom1
                )
        );

        viewPager.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}