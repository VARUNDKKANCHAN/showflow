package com.example.showflow;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movies;
    private int itemLayoutId;

    public MovieAdapter(List<Movie> movies, int itemLayoutId) {
        this.movies = movies;
        this.itemLayoutId = itemLayoutId;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(itemLayoutId, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.movieTitle.setText(movie.getTitle());

        // Load image using Glide
        if (movie.getPosterResourceId() != 0) {
            // Load from local drawable resource
            Glide.with(holder.itemView.getContext())
                    .load(movie.getPosterResourceId())
                    .placeholder(R.drawable.ic_movie_placeholder)
                    .error(R.drawable.ic_movie_placeholder)
                    .into(holder.moviePoster);
        } else if (movie.getPosterUrl() != null && !movie.getPosterUrl().isEmpty()) {
            // Load from URL
            Glide.with(holder.itemView.getContext())
                    .load(movie.getPosterUrl())
                    .placeholder(R.drawable.ic_movie_placeholder)
                    .error(R.drawable.ic_movie_placeholder)
                    .into(holder.moviePoster);
        } else {
            // If neither resource ID nor URL is available, show placeholder
            holder.moviePoster.setImageResource(R.drawable.ic_movie_placeholder);
        }

        // Set genre if the TextView exists in the layout and genre is available
        if (holder.movieGenre != null && movie.getGenre() != null && !movie.getGenre().isEmpty()) {
            holder.movieGenre.setVisibility(View.VISIBLE);
            holder.movieGenre.setText(movie.getGenre());
        } else if (holder.movieGenre != null) {
            holder.movieGenre.setVisibility(View.GONE); // Hide if no genre
        }
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView moviePoster;
        TextView movieTitle;
        TextView movieGenre; // This will be null if item_movie_poster.xml is used

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            moviePoster = itemView.findViewById(R.id.iv_movie_poster);
            movieTitle = itemView.findViewById(R.id.tv_movie_title);
            movieGenre = itemView.findViewById(R.id.tv_movie_genre); // Present in item_movie_grid.xml
        }
    }
}