package com.example.whoyouare;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class screen4 extends AppCompatActivity {
    MediaPlayer player;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_screen4);

        ViewPager2 vp2 = findViewById(R.id.viewPagerx);
        TabLayout tb2 = findViewById(R.id.tabLayout2);

        List<Integer> imageList = new ArrayList<>();
        imageList.add(R.drawable.vtn1);
        imageList.add(R.drawable.vtn2);
        imageList.add(R.drawable.vtn3);
        imageList.add(R.drawable.vtn4);


        SliderAdapter adapter = new SliderAdapter(imageList);
        vp2.setAdapter(adapter);

        new TabLayoutMediator(tb2, vp2, (tab, position) -> {

        }).attach();

        player=MediaPlayer.create(this,R.raw.funny);
        player.start();
    }

    public void onBackPressed() {
        super.onBackPressed();
        player.stop();
    }
}