package com.example.cookiemonster;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    TextView textView, textStatus;
    Button btnEat, btnRefresh;
    boolean isHungry = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        textView = findViewById(R.id.textView);
        textStatus = findViewById(R.id.textStatus);
        btnEat = findViewById(R.id.btnEat);
        btnRefresh = findViewById(R.id.btnRefresh);

        // Load Hungry GIF initially
        Glide.with(this).asGif().load(R.drawable.hungry).into(imageView);

        btnEat.setOnClickListener(v -> {
            if (isHungry) {
                Glide.with(this).asGif().load(R.drawable.full).into(imageView);
                textView.setText("I'm so full");
                textStatus.setText("Yummy! That was delicious 😋");
                btnEat.setText("DONE");
                isHungry = false;
            }
        });

        btnRefresh.setOnClickListener(v -> {
            Glide.with(this).asGif().load(R.drawable.hungry).into(imageView);
            textView.setText("I'm so hungry");
            textStatus.setText("Please feed me a cookie!");
            btnEat.setText("EAT COOKIE");
            isHungry = true;
        });
    }
}
