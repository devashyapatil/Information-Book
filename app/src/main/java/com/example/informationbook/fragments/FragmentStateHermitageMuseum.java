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

public class FragmentStateHermitageMuseum extends Fragment {

    public static FragmentStateHermitageMuseum newInstance(){ return new FragmentStateHermitageMuseum();}

    private ImageView imageViewStateHeritage;
    private ProgressBar progressBarStateHeritage;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_statehermitagemuseum,container,false);

        imageViewStateHeritage = view.findViewById(R.id.imageViewStateHeritage);
        progressBarStateHeritage = view.findViewById(R.id.progressBarStateHeritage);

        Picasso.get().load("https://cdn.britannica.com/39/117239-050-9315F482/Hermitage-St-Petersburg.jpg")
                .into(imageViewStateHeritage, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarStateHeritage.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarStateHeritage.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
