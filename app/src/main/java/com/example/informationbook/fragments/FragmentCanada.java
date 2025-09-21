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

public class FragmentCanada extends Fragment {

    // Factory method: Creates a new instance of this fragment
    // (useful in case we want to pass arguments later)
    public static FragmentCanada newInstance() {
        return new FragmentCanada();
    }

    // UI elements
    private ImageView imageViewCanada;   // To display Canada's flag
    private ProgressBar progressBarCanada; // To show loading state while image loads

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate (create) the layout for this fragment from XML file: fragment_canada.xml
        View view = inflater.inflate(R.layout.fragment_canada, container, false);

        // Find ImageView and ProgressBar from the inflated layout
        imageViewCanada = view.findViewById(R.id.imageViewCanada);
        progressBarCanada = view.findViewById(R.id.progressBarCanada);

        // Use Picasso to load Canada's flag image from the internet into the ImageView
        Picasso.get()
                .load("https://imgs.search.brave.com/tU0fYJqlrL3WrYjlkvf37nyS5Y__03dxKfBWSOc" +
                        "_efw/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly91cGxv/YWQud2lraW1lZGlh/Lm9yZy93aWtpcGVk" +
                        "/aWEvY29tbW9ucy90/aHVtYi9kL2Q5L0Zs/YWdfb2ZfQ2FuYWRh/XyUyOFBhbnRvbmUl/" +
                        "Mjkuc3ZnLzUxMnB4/LUZsYWdfb2ZfQ2Fu/YWRhXyUyOFBhbnRv/bmUlMjkuc3ZnLnBu/Zw")

                // Load image into ImageView with callbacks for success/error
                .into(imageViewCanada, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // ✅ Image loaded successfully
                        // Hide ProgressBar because image is now visible
                        progressBarCanada.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        // ❌ Image failed to load
                        // Show error message (toast popup) to user
                        Toast.makeText(getContext(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                        // Hide ProgressBar anyway so it doesn’t spin forever
                        progressBarCanada.setVisibility(View.INVISIBLE);
                    }
                });

        // Return the fully prepared view for this fragment
        return view;
    }
}
