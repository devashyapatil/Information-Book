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

public class FragmentChina extends Fragment {

    // Factory method: Creates a new instance of this fragment
    // (useful in case we want to pass arguments later)
    public static FragmentChina newInstance() {
        return new FragmentChina();
    }

    // UI elements
    private ImageView imageViewChina;   // To display China's flag
    private ProgressBar progressBarChina; // To show loading state while image loads

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate (create) the layout for this fragment from XML file: fragment_china.xml
        View view = inflater.inflate(R.layout.fragment_china, container, false);

        // Find ImageView and ProgressBar from the inflated layout
        imageViewChina = view.findViewById(R.id.imageViewChina);
        progressBarChina = view.findViewById(R.id.progressBarChina);

        // Use Picasso to load China's flag image from the internet into the ImageView
        Picasso.get()
                .load("https://imgs.search.brave.com/-nOZWHY6DCW7iFM5WqPxMTA5ojzHZ3yemF3fYmczYMI" +
                        "/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly91cGxv/YWQud2lraW1lZGlh/Lm9yZy93aWtpcGVk/" +
                        "aWEvY29tbW9ucy90/aHVtYi9mL2ZhL0Zs/YWdfb2ZfdGhlX1Bl/b3BsZSUyN3NfUmVw/" +
                        "dWJsaWNfb2ZfQ2hp/bmEuc3ZnLzUxMnB4/LUZsYWdfb2ZfdGhl/X1Blb3BsZSUyN3Nf/" +
                        "UmVwdWJsaWNfb2Zf/Q2hpbmEuc3ZnLnBu/Zw")

                // Load image into ImageView with callbacks for success/error
                .into(imageViewChina, new com.squareup.picasso.Callback() {
                    @Override
                    public void onSuccess() {
                        // ✅ Image loaded successfully
                        // Hide ProgressBar because image is now visible
                        progressBarChina.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        // ❌ Image failed to load
                        // Show error message (toast popup) to user
                        Toast.makeText(getContext(), e.getLocalizedMessage(), Toast.LENGTH_LONG).show();
                        // Hide ProgressBar anyway so it doesn’t spin forever
                        progressBarChina.setVisibility(View.INVISIBLE);
                    }
                });

        // Return the fully prepared view for this fragment
        return view;
    }
}
