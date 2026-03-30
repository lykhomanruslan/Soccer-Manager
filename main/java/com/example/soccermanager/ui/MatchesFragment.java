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
import com.example.soccermanager.adapter.MatchAdapter;
import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.model.Match;
import com.example.soccermanager.repository.MatchRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class MatchesFragment extends Fragment implements FilterableFragment {
    private final MatchRepository repository = new MatchRepository();
    private MatchAdapter adapter;
    private String currentQuery = "";
    private int currentSortOption = 0;

    public MatchesFragment() {
        repository.addAll(DataProvider.matchProvider().getItems());
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recycler_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new MatchAdapter(match -> Toast.makeText(requireContext(), match.getName(), Toast.LENGTH_SHORT).show());
        recyclerView.setAdapter(adapter);
        applyFilters(currentQuery, currentSortOption);
        return view;
    }

    @Override
    public void applyFilters(String query, int sortOptionIndex) {
        currentQuery = query == null ? "" : query.trim();
        currentSortOption = sortOptionIndex;

        String safeQuery = currentQuery.toLowerCase(Locale.getDefault());
        List<Match> filtered = safeQuery.isEmpty()
                ? repository.getAll()
                : repository.filter(match -> match.getHomeTeam().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || match.getAwayTeam().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || match.getCompetition().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || match.getDate().toLowerCase(Locale.getDefault()).contains(safeQuery));

        Comparator<Match> comparator;
        if (sortOptionIndex == 1) {
            comparator = (first, second) -> second.getName().compareToIgnoreCase(first.getName());
        } else if (sortOptionIndex == 2) {
            comparator = Comparator.comparing(Match::getDate).reversed();
        } else {
            comparator = Comparator.comparing(Match::getName, String.CASE_INSENSITIVE_ORDER);
        }

        List<Match> sorted = filtered.stream()
                .sorted(comparator)
                .collect(Collectors.toList());

        if (adapter != null) {
            adapter.setItems(sorted);
        }
    }
}
