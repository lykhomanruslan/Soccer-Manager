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
import com.example.soccermanager.adapter.TeamAdapter;
import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.iterator.TeamIterator;
import com.example.soccermanager.model.Team;
import com.example.soccermanager.repository.TeamRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class TeamsFragment extends Fragment implements FilterableFragment {
    private final TeamRepository repository = new TeamRepository();
    private TeamAdapter adapter;
    private String currentQuery = "";
    private int currentSortOption = 0;

    public TeamsFragment() {
        repository.addAll(DataProvider.teamProvider().getItems());
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recycler_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new TeamAdapter(team -> Toast.makeText(requireContext(), team.getName(), Toast.LENGTH_SHORT).show());
        recyclerView.setAdapter(adapter);
        applyFilters(currentQuery, currentSortOption);
        return view;
    }

    @Override
    public void applyFilters(String query, int sortOptionIndex) {
        currentQuery = query == null ? "" : query.trim();
        currentSortOption = sortOptionIndex;

        String safeQuery = currentQuery.toLowerCase(Locale.getDefault());
        List<Team> filtered = safeQuery.isEmpty()
                ? repository.getAll()
                : repository.filter(team -> team.getName().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || team.getLeague().toLowerCase(Locale.getDefault()).contains(safeQuery)
                || team.getCountry().toLowerCase(Locale.getDefault()).contains(safeQuery));

        Comparator<Team> comparator;
        if (sortOptionIndex == 1) {
            comparator = (first, second) -> second.getName().compareToIgnoreCase(first.getName());
        } else if (sortOptionIndex == 2) {
            comparator = Comparator.comparing(Team::getLeague, String.CASE_INSENSITIVE_ORDER)
                    .thenComparing(Team::getName, String.CASE_INSENSITIVE_ORDER);
        } else {
            comparator = Comparator.comparing(Team::getName, String.CASE_INSENSITIVE_ORDER);
        }

        List<Team> sorted = filtered.stream()
                .sorted(comparator)
                .collect(Collectors.toList());

        TeamIterator iterator = new TeamIterator(sorted);
        List<Team> iteratorResult = new ArrayList<>();
        while (iterator.hasNext()) {
            iteratorResult.add(iterator.next());
        }

        if (adapter != null) {
            adapter.setItems(iteratorResult);
        }
    }
}
