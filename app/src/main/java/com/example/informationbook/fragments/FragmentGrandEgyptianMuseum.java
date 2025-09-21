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
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;

public class FragmentGrandEgyptianMuseum extends Fragment {

    public static FragmentGrandEgyptianMuseum newInstance(){ return new FragmentGrandEgyptianMuseum();}

    private ImageView imageViewGrandEgyptianMuseum;
    private ProgressBar progressBarGrandEgyptianMuseum;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_grandegyptianmuseum,container,false);

        imageViewGrandEgyptianMuseum = view.findViewById(R.id.imageViewGrandEgyptianMuseum);
        progressBarGrandEgyptianMuseum = view.findViewById(R.id.progressBarGrandEgyptianMuseum);

        Picasso.get().load("https://media.voguearabia.com/photos/6808cf6ef6536e69206b6bc8/" +
                        "16:9/w_6352,h_3573,c_limit/1737979506_informations22.jpg")
                .into(imageViewGrandEgyptianMuseum, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarGrandEgyptianMuseum.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarGrandEgyptianMuseum.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
