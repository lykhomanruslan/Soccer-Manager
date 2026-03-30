package com.example.soccermanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccermanager.R;
import com.example.soccermanager.model.Player;

import java.util.ArrayList;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {
    public interface OnPlayerClickListener {
        void onPlayerClick(Player player);
    }

    private final List<Player> items = new ArrayList<>();
    private final OnPlayerClickListener listener;

    public PlayerAdapter(OnPlayerClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Player> players) {
        items.clear();
        if (players != null) {
            items.addAll(players);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        holder.bind(items.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class PlayerViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleText;
        private final TextView subtitleText;
        private final TextView infoText;

        PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.titleText);
            subtitleText = itemView.findViewById(R.id.subtitleText);
            infoText = itemView.findViewById(R.id.infoText);
        }

        void bind(Player player, OnPlayerClickListener listener) {
            titleText.setText(player.getName());
            subtitleText.setText(player.getPosition() + " • " + player.getTeam());
            infoText.setText("Age: " + player.getAge() + " • " + player.getNationality() + " • #" + player.getJerseyNumber());
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onPlayerClick(player);
                }
            });
        }
    }
}
