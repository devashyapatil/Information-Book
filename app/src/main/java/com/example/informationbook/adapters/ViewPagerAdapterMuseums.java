package com.example.informationbook.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.informationbook.fragments.FragmentGrandEgyptianMuseum;
import com.example.informationbook.fragments.FragmentMetropolitanMuseumofArt;
import com.example.informationbook.fragments.FragmentMuseumLouvre;
import com.example.informationbook.fragments.FragmentMuseumOfFuture;
import com.example.informationbook.fragments.FragmentStateHermitageMuseum;

public class ViewPagerAdapterMuseums extends FragmentStateAdapter {
    public ViewPagerAdapterMuseums(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        Fragment fragment;

        switch (position){
            case 0:
                fragment = FragmentMuseumOfFuture.newInstance();
                break;
            case 1:
                fragment = FragmentMuseumLouvre.newInstance();
                break;
            case 2:
                fragment = FragmentStateHermitageMuseum.newInstance();
                break;
            case 3:
                fragment = FragmentMetropolitanMuseumofArt.newInstance();
                break;
            case 4:
                fragment = FragmentGrandEgyptianMuseum.newInstance();
                break;
            default:
                return null;
        }
        return fragment;
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}
