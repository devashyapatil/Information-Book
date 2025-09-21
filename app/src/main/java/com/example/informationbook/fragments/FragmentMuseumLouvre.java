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

public class FragmentMuseumLouvre extends Fragment {

    public static FragmentMuseumLouvre newInstance(){ return new FragmentMuseumLouvre();}

    private ImageView imageViewMusLouvre;
    private ProgressBar progressBarMusLouvre;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_museumlouvre,container,false);

        imageViewMusLouvre = view.findViewById(R.id.imageViewMusLouvre);
        progressBarMusLouvre = view.findViewById(R.id.progressBarMusLouvre);

        Picasso.get().load("https://images.squarespace-cdn.com/content/v1" +
                        "/5edbbcf3253cf824ff6fd101/1746622908134-MQR1S54WLIG8YDQQAB3Y/1.jpg")
                .into(imageViewMusLouvre, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarMusLouvre.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarMusLouvre.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
