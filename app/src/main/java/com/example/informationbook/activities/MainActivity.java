package com.example.informationbook.activities;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.informationbook.adapters.AdapterClass;
import com.example.informationbook.ModelClass;
import com.example.informationbook.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // RecyclerView → to display data in grid format (scrollable list of cards)
    private RecyclerView recyclerView;

    // ArrayList → holds all our data items (ModelClass objects)
    private ArrayList arrayList;

    // Adapter → bridge between data (ArrayList) and RecyclerView UI
    private AdapterClass adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enables edge-to-edge layout (content can extend into status/navigation bars for modern look)
        EdgeToEdge.enable(this);

        // Set the UI layout of this activity (defined in res/layout/activity_main.xml)
        setContentView(R.layout.activity_main);

        // Adjusts padding so content doesn’t overlap with system bars (status bar, navigation bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Find RecyclerView from layout
        recyclerView = findViewById(R.id.recyclerView);

        // Set layout manager → Grid with 2 columns (like a dashboard menu)
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        // Initialize ArrayList to store ModelClass objects
        arrayList = new ArrayList<>();

        // Create data items (each item = category card in the RecyclerView)
        // ModelClass(String id, String displayName)
        ModelClass modelClass1 = new ModelClass("countries", "The Countries");
        ModelClass modelClass2 = new ModelClass("gamers", "The Gamers");
        ModelClass modelClass3 = new ModelClass("museum", "The Museum");
        ModelClass modelClass4 = new ModelClass("sevenwonders", "Seven Wonders");

        // Add data items into ArrayList
        arrayList.add(modelClass1);
        arrayList.add(modelClass2);
        arrayList.add(modelClass3);
        arrayList.add(modelClass4);

        // Initialize adapter with data (arrayList) and context (this activity)
        adapter = new AdapterClass(arrayList, this);

        // Connect adapter to RecyclerView → now data will be displayed on screen
        recyclerView.setAdapter(adapter);
    }
}
