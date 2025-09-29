package com.example.showflow;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvTopMovies;
    private RecyclerView rvUpcomingMovies;
    private MovieAdapter topMoviesAdapter;
    private MovieAdapter upcomingMoviesAdapter;
    private ArrayList<Movie> topMoviesList = new ArrayList<>();
    private ArrayList<Movie> upcomingMoviesList = new ArrayList<>();

    private TextView tvTopMoviesSeeAll;
    private TextView tvUpcomingMoviesSeeAll;

    // Array of drawable movie data: {resourceId, title, genre}
    private static final Object[][] MOVIE_DRAWABLE_DATA = {
            {R.drawable.interstellar, "Interstellar", "Sci-Fi"},
            {R.drawable.aladdin, "Aladdin", "Fantasy"},
            {R.drawable.thecommuter, "The Commuter", "Action"},
            {R.drawable.superman, "Superman", "Action"},
            {R.drawable.thebatman, "The Batman", "Action"},
            {R.drawable.deadpool1, "Deadpool", "Action"},
            {R.drawable.oppenheimer, "Oppenheimer", "Drama"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvTopMovies = findViewById(R.id.rv_top_movies);
        rvUpcomingMovies = findViewById(R.id.rv_upcoming_movies);
        tvTopMoviesSeeAll = findViewById(R.id.tv_top_movies_see_all);
        tvUpcomingMoviesSeeAll = findViewById(R.id.tv_upcoming_movies_see_all);

        rvTopMovies.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        populateTopMovies();
        topMoviesAdapter = new MovieAdapter(topMoviesList, R.layout.item_movie_poster);
        rvTopMovies.setAdapter(topMoviesAdapter);

        rvUpcomingMovies.setLayoutManager(new GridLayoutManager(this, 2));
        populateUpcomingMovies();
        upcomingMoviesAdapter = new MovieAdapter(upcomingMoviesList, R.layout.item_movie_grid);
        rvUpcomingMovies.setAdapter(upcomingMoviesAdapter);

        tvTopMoviesSeeAll.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MovieListActivity.class);
            intent.putExtra(MovieListActivity.EXTRA_CATEGORY_TITLE, "Top Movies");
            intent.putParcelableArrayListExtra(MovieListActivity.EXTRA_MOVIE_LIST, topMoviesList);
            startActivity(intent);
        });

        tvUpcomingMoviesSeeAll.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MovieListActivity.class);
            intent.putExtra(MovieListActivity.EXTRA_CATEGORY_TITLE, "Upcoming Movies");
            intent.putParcelableArrayListExtra(MovieListActivity.EXTRA_MOVIE_LIST, upcomingMoviesList);
            startActivity(intent);
        });
    }

    private void populateTopMovies() {
        topMoviesList.clear();
        // Populate with 8 movies, cycling through the MOVIE_DRAWABLE_DATA
        for (int i = 0; i < 8; i++) {
            Object[] movieData = MOVIE_DRAWABLE_DATA[i % MOVIE_DRAWABLE_DATA.length];
            topMoviesList.add(new Movie(
                (String) movieData[1],
                (Integer) movieData[0],
                (String) movieData[2]
            ));
        }
    }

    private void populateUpcomingMovies() {
        upcomingMoviesList.clear();
        // Populate with 8 movies, cycling through MOVIE_DRAWABLE_DATA with an offset for variety
        for (int i = 0; i < 8; i++) {
            Object[] movieData = MOVIE_DRAWABLE_DATA[(i + 3) % MOVIE_DRAWABLE_DATA.length]; // Start from a different movie
            upcomingMoviesList.add(new Movie(
                (String) movieData[1],
                (Integer) movieData[0],
                (String) movieData[2]
            ));
        }
    }
}