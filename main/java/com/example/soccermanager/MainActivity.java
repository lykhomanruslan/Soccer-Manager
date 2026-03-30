package com.example.soccermanager;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.soccermanager.ui.FilterableFragment;
import com.example.soccermanager.ui.MainPagerAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    private final String[] tabTitles = {"Teams", "Players", "Matches"};
    private MainPagerAdapter pagerAdapter;
    private ViewPager2 viewPager;
    private SearchView searchView;
    private Spinner sortSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        searchView = findViewById(R.id.searchView);
        sortSpinner = findViewById(R.id.sortSpinner);

        pagerAdapter = new MainPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);
        viewPager.setOffscreenPageLimit(3);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(tabTitles[position])
        ).attach();

        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.sort_options,
                android.R.layout.simple_spinner_item
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sortSpinner.setAdapter(spinnerAdapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                updateVisibleFragment();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                updateVisibleFragment();
                return true;
            }
        });

        sortSpinner.post(this::attachSortListener);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateVisibleFragment();
            }
        });

        updateVisibleFragment();
    }

    private void attachSortListener() {
        sortSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                updateVisibleFragment();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {
                updateVisibleFragment();
            }
        });
    }

    private void updateVisibleFragment() {
        int currentPosition = viewPager.getCurrentItem();
        FilterableFragment fragment = pagerAdapter.getFilterableFragment(currentPosition);
        if (fragment != null) {
            String query = searchView.getQuery() == null ? "" : searchView.getQuery().toString();
            fragment.applyFilters(query, sortSpinner.getSelectedItemPosition());
        }
    }
}
