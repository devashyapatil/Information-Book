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

public class FragmentUS extends Fragment {

    // Factory method: Creates a new instance of this fragment
    // (useful in case we want to pass arguments later)
    public static FragmentUS newInstance() {
        return new FragmentUS();
    }

    // UI elements
    private ImageView imageViewUS;   // To display US's flag
    private ProgressBar progressBarUS; // To show loading state while image loads

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate (create) the layout for this fragment from XML file: fragment_unitedstates.xml
        View view = inflater.inflate(R.layout.fragment_unitedstates, container, false);

        // Find ImageView and ProgressBar from the inflated layout
        imageViewUS = view.findViewById(R.id.imageViewUS);
        progressBarUS = view.findViewById(R.id.progressBarUS);

        // Use Picasso to load US's flag image from the internet into the ImageView
        Picasso.get()
                .load("https://imgs.search.brave.com/v3PiecF2QOt1QaPkt7t4AT7ybYAgqu8PHxmq91pVi0k" +
                        "/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly91cGxv/YWQud2lraW1lZGlh/Lm9yZy93aWtpcGVk/" +
                        "aWEvY29tbW9ucy90/aHVtYi83LzcxL0Zs/YWdfb2ZfdGhlX1Vu/aXRlZF9TdGF0ZXNf/JTI4V2ViX0NvbG9y" +
                        "/cyUyOS5zdmcvNTEy/cHgtRmxhZ19vZl90/aGVfVW5pdGVkX1N0/YXRlc18lMjhXZWJf/Q29sb3JzJTI5LnN2/Zy5wbmc")
                // Load image into ImageView with callbacks for success/error
                .into(imageViewUS, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // ✅ Image loaded successfully
                        // Hide ProgressBar because image is now visible
                        progressBarUS.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        // ❌ Image failed to load
                        // Show error message (toast popup) to user
                        Toast.makeText(getContext(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                        // Hide ProgressBar anyway so it doesn’t spin forever
                        progressBarUS.setVisibility(View.INVISIBLE);
                    }
                });

        // Return the fully prepared view for this fragment
        return view;
    }
}
