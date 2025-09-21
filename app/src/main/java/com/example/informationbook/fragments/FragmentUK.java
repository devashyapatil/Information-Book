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

public class FragmentUK extends Fragment {
    public static FragmentUK newInstance(){
        return new FragmentUK();
    }

    private ImageView imageViewUK;
    private ProgressBar progressBarUK;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_uk,container,false);

        imageViewUK = view.findViewById(R.id.imageViewUK);
        progressBarUK = view.findViewById(R.id.progressBarUK);

        Picasso.get().load("https://imgs.search.brave.com/qjF3ulCpGrexJeiDWxtI99zej8evg_n-NXH3BAtOYZ4/rs:fit:860:0:0:0/g:ce/" +
                        "aHR0cHM6Ly9jZG4u/cGl4YWJheS5jb20v/cGhvdG8vMjAxNS8x/MS8wNi8xMy8yOS91/bmlvbi1qYWNrLTEw/Mjc4OTNfNjQwLmpw/Zw")
                .networkPolicy(NetworkPolicy.NO_CACHE)
                .into(imageViewUK, new com.squareup.picasso.Callback(){
                    @Override
                    public void onSuccess() {
                        progressBarUK.setVisibility(View.INVISIBLE);

                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarUK.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
