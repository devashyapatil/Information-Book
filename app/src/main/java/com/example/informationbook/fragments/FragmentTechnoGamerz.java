package com.example.informationbook.fragments;

import android.os.Bundle;
import android.view.InflateException;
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

public class FragmentTechnoGamerz extends Fragment {

    public static FragmentTechnoGamerz newInstance() {return new FragmentTechnoGamerz();}

    private ImageView imageViewTechnoGamerz;
    private ProgressBar progressBarTechnoGamerz;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_technogamerz,container,false);

        imageViewTechnoGamerz = view.findViewById(R.id.imageViewTechnoGamerz);
        progressBarTechnoGamerz  = view.findViewById(R.id.progressBarTechnoGamerz);

        Picasso.get().load("https://imgs.search.brave.com/hiAZcCeMk1s0yQIoDURMYNZJkWzoQ1DPWZjvADMogrk/" +
                        "rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly93YWxs/cGFwZXJzLmNvbS9p/bWFnZXMvZmVhdHVy/ZWQvdGVjaG5" +
                        "vLWdh/bWVyei1pMXlrejVs/cXJubzlxeGxrLmpw/Zw")
                .into(imageViewTechnoGamerz, new Callback() {
                    @Override
                    public void onSuccess() {
                        progressBarTechnoGamerz.setVisibility(View.INVISIBLE);
                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarTechnoGamerz.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
