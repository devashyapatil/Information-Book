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

public class FragmentMetropolitanMuseumofArt extends Fragment {

    public static FragmentMetropolitanMuseumofArt newInstance(){ return new FragmentMetropolitanMuseumofArt();}

    private ImageView imageViewMetropolitanMusofArt;
    private ProgressBar progressBarMetropolitanMusofArt;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_metropolitanmuseumofart,container,false);

        imageViewMetropolitanMusofArt = view.findViewById(R.id.imageViewMetropolitanMusofArt);
        progressBarMetropolitanMusofArt = view.findViewById(R.id.progressBarMetropolitanMusofArt);

        Picasso.get().load("https://giorgifoundation.org/wp-content/uploads/2020/08/met-hero.jpg")
                .into(imageViewMetropolitanMusofArt, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarMetropolitanMusofArt.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarMetropolitanMusofArt.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
