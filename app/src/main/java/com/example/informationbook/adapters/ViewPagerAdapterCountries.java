package com.example.informationbook.adapters;

// Required imports for Fragment, FragmentManager, Lifecycle, and ViewPager2 adapter
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

// Import the fragment classes for each country
import com.example.informationbook.fragments.FragmentCanada;
import com.example.informationbook.fragments.FragmentChina;
import com.example.informationbook.fragments.FragmentGermany;
import com.example.informationbook.fragments.FragmentIndia;
import com.example.informationbook.fragments.FragmentRussia;
import com.example.informationbook.fragments.FragmentUK;
import com.example.informationbook.fragments.FragmentUS;

/**
 * ViewPagerAdapterCountries
 * -------------------------
 * This adapter connects the ViewPager2 with different country fragments (UK, Russia, India).
 * It decides which fragment should appear on each page when the user swipes.
 */
public class ViewPagerAdapterCountries extends FragmentStateAdapter {

    // Constructor: called when creating an adapter object.
    // Requires a FragmentManager (to handle fragment transactions)
    // and Lifecycle (to manage fragment states like start, stop, destroy).
    public ViewPagerAdapterCountries(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    /**
     * createFragment()
     * ----------------
     * Decides which Fragment should be displayed based on the position (page index).
     * Position starts from 0 and increases for each page.
     */
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        Fragment fragment;

        switch(position) {
            // Page 0 → Show UK Fragment
            case 0:
                fragment = FragmentUK.newInstance();
                break;

            // Page 1 → Show Russia Fragment
            case 1:
                fragment = FragmentRussia.newInstance();
                break;

            // Page 2 → Show India Fragment
            case 2:
                fragment = FragmentIndia.newInstance();
                break;
            case 3:
                fragment = FragmentChina.newInstance();
                break;
            case 4:
                fragment = FragmentUS.newInstance();
                break;
            case 5:
                fragment = FragmentCanada.newInstance();
                break;
            case 6:
                fragment = FragmentGermany.newInstance();
                break;

            // If position is invalid, return null (shouldn’t happen normally).
            default:
                return null;
        }

        return fragment; // Return the correct fragment to be shown in ViewPager
    }

    /**
     * getItemCount()
     * --------------
     * Tells the ViewPager how many pages/fragments exist in total.
     * Currently, there are 3 countries → UK, Russia, India.
     */
    @Override
    public int getItemCount() {
        return 7;
    }
}
