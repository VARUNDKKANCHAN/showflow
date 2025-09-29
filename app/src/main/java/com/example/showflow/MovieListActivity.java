package com.example.showflow;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
// It's good practice to use the interface List for declarations if possible,
// but ArrayList is needed for getParcelableArrayListExtra

public class MovieListActivity extends AppCompatActivity {

    public static final String EXTRA_CATEGORY_TITLE = "com.example.showflow.EXTRA_CATEGORY_TITLE";
    public static final String EXTRA_MOVIE_LIST = "com.example.showflow.EXTRA_MOVIE_LIST";

    private RecyclerView rvMovieList;
    private MovieAdapter movieAdapter;
    private ArrayList<Movie> movieList = new ArrayList<>(); // Initialize to avoid null
    private String categoryTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_list);

        Toolbar toolbar = findViewById(R.id.toolbar_movie_list);
        setSupportActionBar(toolbar);

        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra(EXTRA_CATEGORY_TITLE)) {
                categoryTitle = intent.getStringExtra(EXTRA_CATEGORY_TITLE);
            }
            if (intent.hasExtra(EXTRA_MOVIE_LIST)) {
                // Retrieve the ArrayList of Movie objects
                ArrayList<Movie> passedList = intent.getParcelableArrayListExtra(EXTRA_MOVIE_LIST);
                if (passedList != null) {
                    movieList = passedList;
                }
            }
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(categoryTitle != null ? categoryTitle : "Movies");
        }

        rvMovieList = findViewById(R.id.rv_movie_list);
        rvMovieList.setLayoutManager(new GridLayoutManager(this, 2)); // Use 2 columns by default

        // The movieList is now populated from the intent or is an empty list
        movieAdapter = new MovieAdapter(movieList, R.layout.item_movie_grid); // Using item_movie_grid layout
        rvMovieList.setAdapter(movieAdapter);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed(); // Navigate back when the home/up button is pressed
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}