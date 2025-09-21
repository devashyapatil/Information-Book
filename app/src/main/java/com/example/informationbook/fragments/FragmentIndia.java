package com.example.informationbook.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.informationbook.R;
import com.squareup.picasso.NetworkPolicy;
import com.squareup.picasso.Picasso;

public class FragmentIndia extends Fragment {

    // Factory method: Creates a new instance of this fragment
    // (useful in case we want to pass arguments later)
    public static FragmentIndia newInstance() {
        return new FragmentIndia();
    }

    // UI elements
    private ImageView imageViewIndia;   // To display India's flag
    private ProgressBar progressBarIndia; // To show loading state while image loads

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate (create) the layout for this fragment from XML file: fragment_india.xml
        View view = inflater.inflate(R.layout.fragment_india, container, false);

        // Find ImageView and ProgressBar from the inflated layout
        imageViewIndia = view.findViewById(R.id.imageViewIndia);
        progressBarIndia = view.findViewById(R.id.progressBarIndia);

        // Use Picasso to load India's flag image from the internet into the ImageView
        Picasso.get()
                .load("https://imgs.search.brave.com/u9dIl9EC2etXhAWZy_aTC6nOX5AhrHOEAc5kMfGdSmw/rs:fit:" +
                        "860:0:0:0/g:ce/aHR0cHM6Ly91cGxv/YWQud2lraW1lZGlh/Lm9yZy93aWtpcGVk/aWEvZW4vdGh1bWIv/NC80MS9" +
                        "GbGFnX29m/X0luZGlhLnN2Zy81/MTJweC1GbGFnX29m/X0luZGlhLnN2Zy5w/bmc")
                // Don’t use cached image; always fetch from network
                // (useful if the source image can change, but slower than cache)
                .networkPolicy(NetworkPolicy.NO_CACHE)
                // Load image into ImageView with callbacks for success/error
                .into(imageViewIndia, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // ✅ Image loaded successfully
                        // Hide ProgressBar because image is now visible
                        progressBarIndia.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        // ❌ Image failed to load
                        // Show error message (toast popup) to user
                        Toast.makeText(getContext(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                        // Hide ProgressBar anyway so it doesn’t spin forever
                        progressBarIndia.setVisibility(View.INVISIBLE);
                    }
                });

        // Return the fully prepared view for this fragment
        return view;
    }
}
