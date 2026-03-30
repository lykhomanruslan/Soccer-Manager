package com.example.soccermanager.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccermanager.R;
import com.example.soccermanager.adapter.PlayerAdapter;
import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.model.Player;
import com.example.soccermanager.repository.PlayerRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class PlayersFragment extends Fragment implements FilterableFragment {
    private final PlayerRepository repository = new PlayerRepository();
    private PlayerAdapter adapter;
    private String currentQuery = "";
    private int currentSortOption = 0;

    public PlayersFragment() {
        repository.addAll(DataProvider.playerProvider().getItems());
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recycler_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new PlayerAdapter(player -> Toast.makeText(requireContext(), player.getName(), Toast.LENGTH_SHORT).show());
        recyclerView.setAdapter(adapter);
        applyFilters(currentQuery, currentSortOption);
        return view;
    }

    @Override
    public void applyFilters(String query, int sortOptionIndex) {
        currentQuery = query == null ? "" : query.trim();
        currentSortOption = sortOptionIndex;

        String safeQuery = currentQuery.toLowerCase(Locale.getDefault());
        List<Player> filtered = safeQuery.isEmpty()
                ? repository.getAll()
                : repository.filter(player -> player.getName().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || player.getTeam().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || player.getPosition().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || player.getNationality().toLowerCase(Locale.getDefault()).contains(safeQuery));

        Comparator<Player> comparator;
        if (sortOptionIndex == 1) {
            comparator = (first, second) -> second.getName().compareToIgnoreCase(first.getName());
        } else if (sortOptionIndex == 2) {
            comparator = Comparator.comparing(Player::getTeam, String.CASE_INSENSITIVE_ORDER)
                    .thenComparing(Player::getName, String.CASE_INSENSITIVE_ORDER);
        } else {
            comparator = Comparator.comparing(Player::getName, String.CASE_INSENSITIVE_ORDER);
        }

        List<Player> sorted = filtered.stream()
                .sorted(comparator)
                .collect(Collectors.toList());

        if (adapter != null) {
            adapter.setItems(sorted);
        }
    }
}
