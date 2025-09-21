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

public class FragmentRussia extends Fragment {
    public static FragmentRussia newInstance(){
        return new FragmentRussia();
    }

    private ImageView imageViewRussia;
    private ProgressBar progressBarRussia;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_russia,container,false);

        imageViewRussia = view.findViewById(R.id.imageViewRussia);
        progressBarRussia = view.findViewById(R.id.progressBarRussia);

        Picasso.get().load("https://imgs.search.brave.com/xZHvn2sDtuuZn0O8QMGIHJ4jeWS4jGQTEzxmD25" +
                        "nRJA/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly91cGxv/YWQud2lraW1lZGlh/Lm9yZy93aWtpcGVk/aWEvZW4" +
                        "vdGh1bWIv/Zi9mMy9GbGFnX29m/X1J1c3NpYS5zdmcv/NTEycHgtRmxhZ19v/Zl9SdXNzaWEuc3Zn/LnBuZw")
                .networkPolicy(NetworkPolicy.NO_CACHE)
                .into(imageViewRussia, new com.squareup.picasso.Callback(){
                    @Override
                    public void onSuccess() {
                        progressBarRussia.setVisibility(View.INVISIBLE);

                    }

                    @Override
                    public void onError(Exception e) {
                        Toast.makeText(getContext(),e.getLocalizedMessage(),Toast.LENGTH_LONG).show();
                        progressBarRussia.setVisibility(View.INVISIBLE);
                    }
                });
        return view;
    }
}
