package com.example.informationbook.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.example.informationbook.R;
import com.example.informationbook.adapters.ViewPagerAdapterMuseums;
import com.example.informationbook.adapters.ViewPagerAdapterWonders;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class museumActivity extends AppCompatActivity {

    private TabLayout tabLayoutMuseums;
    private ViewPager2 viewPagerMuseums;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_museum);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tabLayoutMuseums = findViewById(R.id.tabLayoutMuseums);
        viewPagerMuseums = findViewById(R.id.viewPagerMuseums);

        ViewPagerAdapterMuseums adapter = new ViewPagerAdapterMuseums(getSupportFragmentManager(),getLifecycle());
        viewPagerMuseums.setAdapter(adapter);

        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayoutMuseums, viewPagerMuseums,
                true, true, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                switch (position){
                    case 0:
                        tab.setText("Museum Of Future");
                        break;
                    case 1:
                        tab.setText("Louvre");
                        break;
                    case 2:
                        tab.setText("State Hermitage Museum");
                        break;
                    case 3:
                        tab.setText("Metropolitan Museum of Art");
                        break;
                    case 4:
                        tab.setText("Grand Egyptian Museum");
                        break;
                }
            }
        });
        tabLayoutMediator.attach();
    }
}