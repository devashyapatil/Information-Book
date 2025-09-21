package com.example.informationbook.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.informationbook.ModelClass;
import com.example.informationbook.R;
import com.example.informationbook.activities.countriesActivity;
import com.example.informationbook.activities.gamersActivity;
import com.example.informationbook.activities.museumActivity;
import com.example.informationbook.activities.wondersActivity;

import java.util.ArrayList;

// AdapterClass → connects data (ArrayList of ModelClass) with RecyclerView UI
public class AdapterClass extends RecyclerView.Adapter<AdapterClass.CardViewHolder>{

    // List of data (each item = one card in RecyclerView)
    private ArrayList<ModelClass> modellist;

    // Context → needed for inflating layouts and starting new activities
    private Context context;

    // Constructor to initialize Adapter with data and context
    public AdapterClass(ArrayList<ModelClass> modellist, Context context) {
        this.modellist = modellist;
        this.context = context;
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate card_design.xml layout to create a single card UI
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_design, parent, false);

        // Return a new CardViewHolder (wrapper around card views)
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, @SuppressLint("RecyclerView") int position) {
        // Get the data for this position from modellist
        ModelClass model = modellist.get(position);

        // Set text from ModelClass into TextView
        holder.textViewSplash.setText(model.getCategory());

        // Set image dynamically from drawable folder using image name in ModelClass
        holder.imageViewSplash.setImageResource(
                context.getResources().getIdentifier(model.getImageename(), "drawable", context.getPackageName())
        );

        // Set click listener → when user clicks a card, open respective Activity
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (position == 0) {
                    // Open Countries Activity
                    Intent intent = new Intent(context, countriesActivity.class);
                    context.startActivity(intent);
                }
                if (position == 1) {
                    // Open Gamers Activity
                    Intent intent = new Intent(context, gamersActivity.class);
                    context.startActivity(intent);
                }
                if (position == 2) {
                    // Open Museum Activity
                    Intent intent = new Intent(context, museumActivity.class);
                    context.startActivity(intent);
                }
                if (position == 3) {
                    // Open Wonders Activity
                    Intent intent = new Intent(context, wondersActivity.class);
                    context.startActivity(intent);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        // Returns how many items (cards) are in the list
        return modellist.size();
    }

    // Inner class → Holds references to views inside each card (ViewHolder pattern for performance)
    public class CardViewHolder extends RecyclerView.ViewHolder {
        private ImageView imageViewSplash; // Card image
        private TextView textViewSplash;   // Card title
        private CardView cardView;         // The whole card layout

        public CardViewHolder(@NonNull View itemView) {
            super(itemView);

            // Link Java objects with their XML views
            imageViewSplash = itemView.findViewById(R.id.imageViewSplash);
            textViewSplash = itemView.findViewById(R.id.textViewSplash);
            cardView = itemView.findViewById(R.id.cardView);
        }
    }
}
