package com.example.informationbook.activities;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.example.informationbook.R;
import com.example.informationbook.adapters.ViewPagerAdapterCountries;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * countriesActivity
 * -----------------
 * This activity shows different country fragments (UK, Russia, India)
 * using ViewPager2 + TabLayout.
 *
 * - ViewPager2 = lets users swipe between fragments (pages).
 * - TabLayout = shows tabs on top (United Kingdom, Russia, India).
 * - TabLayoutMediator = connects ViewPager2 with TabLayout so they stay in sync.
 */
public class countriesActivity extends AppCompatActivity {

    // Declare TabLayout and ViewPager2 for countries
    private TabLayout tabLayoutCountries;
    private ViewPager2 viewPagerCountries;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enables edge-to-edge display (UI covers whole screen)
        EdgeToEdge.enable(this);

        // Set the layout file for this activity
        setContentView(R.layout.activity_countries);

        // Handle padding so the layout doesn’t overlap with system bars (status bar, nav bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Link UI components with their IDs from layout
        tabLayoutCountries = findViewById(R.id.tabLayoutCountries);
        viewPagerCountries = findViewById(R.id.viewPagerCountries);

        // Create adapter that provides fragments for the ViewPager2
        ViewPagerAdapterCountries adapter = new ViewPagerAdapterCountries(getSupportFragmentManager(), getLifecycle());

        // Set adapter to the ViewPager2
        viewPagerCountries.setAdapter(adapter);

        /**
         * TabLayoutMediator
         * -----------------
         * Connects TabLayout with ViewPager2 so that:
         * - Swiping changes the tab
         * - Clicking a tab changes the page
         *
         * onConfigureTab() → decides what text to display for each tab.
         */
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(
                tabLayoutCountries,
                viewPagerCountries,
                true,   // autoRefresh: keeps tabs updated if adapter changes
                true,   // smoothScroll: enables smooth animations when switching
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {
                        switch (position) {
                            case 0:
                                tab.setText("United Kingdom");
                                break;
                            case 1:
                                tab.setText("Russia");
                                break;
                            case 2:
                                tab.setText("India");
                                break;
                            case 3:
                                tab.setText("China");
                                break;
                            case 4:
                                tab.setText("United States");
                                break;
                            case 5:
                                tab.setText("Canada");
                                break;
                            case 6:
                                tab.setText("Germany");
                                break;
                        }
                    }
                });

        // Attach TabLayoutMediator → makes TabLayout and ViewPager2 work together
        tabLayoutMediator.attach();
    }
}
