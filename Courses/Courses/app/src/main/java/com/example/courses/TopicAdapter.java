package com.example.courses;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.Holder> {

    private final List<Topic> items;

    public TopicAdapter(List<Topic> items) {
        this.items = items;
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name, count;

        Holder(View v) {
            super(v);
            image = (ImageView) v.findViewById(R.id.imgTopic);
            name = (TextView) v.findViewById(R.id.txtTopicName);
            count = (TextView) v.findViewById(R.id.txtTopicCount);
        }
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_topic, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Topic t = items.get(position);
        h.image.setImageResource(t.imageRes);
        h.name.setText(t.name);
        h.count.setText(String.valueOf(t.count));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
