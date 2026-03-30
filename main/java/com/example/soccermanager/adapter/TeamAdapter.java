package com.example.soccermanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccermanager.R;
import com.example.soccermanager.model.Team;

import java.util.ArrayList;
import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {
    public interface OnTeamClickListener {
        void onTeamClick(Team team);
    }

    private final List<Team> items = new ArrayList<>();
    private final OnTeamClickListener listener;

    public TeamAdapter(OnTeamClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Team> teams) {
        items.clear();
        if (teams != null) {
            items.addAll(teams);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team team = items.get(position);
        holder.bind(team, listener);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class TeamViewHolder extends RecyclerView.ViewHolder {
        private final TextView titleText;
        private final TextView subtitleText;
        private final TextView infoText;

        TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.titleText);
            subtitleText = itemView.findViewById(R.id.subtitleText);
            infoText = itemView.findViewById(R.id.infoText);
        }

        void bind(Team team, OnTeamClickListener listener) {
            titleText.setText(team.getName());
            subtitleText.setText(team.getLeague() + " • " + team.getCountry());
            infoText.setText("Stadium: " + team.getStadium() + " • Founded: " + team.getFoundedYear());
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTeamClick(team);
                }
            });
        }
    }
}
