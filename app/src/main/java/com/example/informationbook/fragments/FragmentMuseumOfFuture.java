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
import com.google.android.material.tabs.TabLayout;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

public class FragmentMuseumOfFuture extends Fragment {

    public static FragmentMuseumOfFuture newInstance(){ return new FragmentMuseumOfFuture();}

    private ImageView imageViewMusOfFuture;
    private ProgressBar progressBarMusOfFuture;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_museumoffuture,container,false);

        imageViewMusOfFuture = view.findViewById(R.id.imageViewMusOfFuture);
        progressBarMusOfFuture = view.findViewById(R.id.progressBarMusOfFuture);

        Picasso.get().load("https://imgs.search.brave.com/q5ynJ2L_gRns4B4m_lHlzwHbp5lqYuVqh1Tgocf1cL8/rs:fit:860:" +
                        "0:0:0/g:ce/aHR0cHM6Ly91cGxv/YWQud2lraW1lZGlh/Lm9yZy93aWtpcGVk/aWEvZW4vdGh1bWIv/OC84Yy9NdX" +
                        "NldW1f/b2ZfdGhlX2Z1dHVy/ZSUyQ19EdWJhaS5q/cGVnLzUxMnB4LU11/c2V1bV9vZl90aGVf/ZnV0dXJlJTJDX0" +
                        "R1/YmFpLmpwZWc")
                .into(imageViewMusOfFuture, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarMusOfFuture.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarMusOfFuture.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
