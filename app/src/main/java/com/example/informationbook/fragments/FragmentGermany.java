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

public class FragmentGermany extends Fragment {

    // Factory method: Creates a new instance of this fragment
    // (useful in case we want to pass arguments later)
    public static FragmentGermany newInstance() {
        return new FragmentGermany();
    }

    // UI elements
    private ImageView imageViewGermany;   // To display Germany's flag
    private ProgressBar progressBarGermany; // To show loading state while image loads

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate (create) the layout for this fragment from XML file: fragment_germany.xml
        View view = inflater.inflate(R.layout.fragment_germany, container, false);

        // Find ImageView and ProgressBar from the inflated layout
        imageViewGermany = view.findViewById(R.id.imageViewGermany);
        progressBarGermany = view.findViewById(R.id.progressBarGermany);

        // Use Picasso to load Germany's flag image from the internet into the ImageView
        Picasso.get()
                .load("https://imgs.search.brave.com/kMZ05GgXTwVx8NjjOtF4OzO0TH1gur_pKKfhlFfoHgw" +
                        "/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly91cGxv/YWQud2lraW1lZGlh/Lm9yZy93aWtpcGVk/aWEvZW4vdGh1bWIv" +
                        "/Yi9iYS9GbGFnX29m/X0dlcm1hbnkuc3Zn/LzUxMnB4LUZsYWdf/b2ZfR2VybWFueS5z/dmcucG5n")

                // Load image into ImageView with callbacks for success/error
                .into(imageViewGermany, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // ✅ Image loaded successfully
                        // Hide ProgressBar because image is now visible
                        progressBarGermany.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        // ❌ Image failed to load
                        // Show error message (toast popup) to user
                        Toast.makeText(getContext(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                        // Hide ProgressBar anyway so it doesn’t spin forever
                        progressBarGermany.setVisibility(View.INVISIBLE);
                    }
                });

        // Return the fully prepared view for this fragment
        return view;
    }
}
