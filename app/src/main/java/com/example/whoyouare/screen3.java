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

public class screen3 extends AppCompatActivity {

    MediaPlayer player;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen3);

        ViewPager2 viewPager2 = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        List<Integer> imageList = new ArrayList<>();
        imageList.add(R.drawable.suman1);
        imageList.add(R.drawable.suman2);
        imageList.add(R.drawable.suman3);
        imageList.add(R.drawable.suman4);
        // ... baki photos add karo

        SliderAdapter adapter = new SliderAdapter(imageList);
        viewPager2.setAdapter(adapter);

        // swipes te dots nu link kita jnda
        new TabLayoutMediator(tabLayout, viewPager2, (tab, position) -> {
            // Dots apne aap bann jange
        }).attach();


        player=MediaPlayer.create(this,R.raw.funny);
        player.start();
    }
    public void onBackPressed() {
        super.onBackPressed();
        player.stop();
    }
}

// activity-> viewpager2-> adapter-> item_slider-> imageView

//Adapter ki karda?
// item_slider layout banaya
// image set kiti
// ViewPager nu de ditta

//ViewPager ki karda?
//➡ swipe detect
//➡ next position mangda adapter ton

//TabLayout ki karda?
//➡ position observe
//➡ dot move karda