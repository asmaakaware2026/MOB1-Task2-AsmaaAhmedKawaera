package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.Holder> {

    private final List<Affirmation> items;

    public AffirmationAdapter(List<Affirmation> items) {
        this.items = items;
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView text;

        Holder(View v) {
            super(v);
            image = (ImageView) v.findViewById(R.id.imgAffirmation);
            text = (TextView) v.findViewById(R.id.txtAffirmation);
        }
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Affirmation a = items.get(position);
        h.image.setImageResource(a.imageRes);
        h.text.setText(a.text);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}