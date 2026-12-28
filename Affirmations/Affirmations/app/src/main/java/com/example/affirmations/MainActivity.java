package com.example.affirmations;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation("I am strong.", R.drawable.image1));
        list.add(new Affirmation("I believe in myself.", R.drawable.image2));
        list.add(new Affirmation("Each day is a new opportunity.", R.drawable.image3));
        list.add(new Affirmation("I am growing every day.", R.drawable.image4));
        list.add(new Affirmation("I am enough.", R.drawable.image5));

        RecyclerView rv = (RecyclerView) findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new AffirmationAdapter(list));
    }
}