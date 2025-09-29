package com.example.showflow;

import android.os.Parcel;
import android.os.Parcelable;

public class Movie implements Parcelable {
    String title;
    String posterUrl; // For URLs
    int posterResourceId; // For local drawable resources (e.g., R.drawable.interstellar)
    String genre;

    // Constructor for URL-based posters
    public Movie(String title, String posterUrl, String genre) {
        this.title = title;
        this.posterUrl = posterUrl;
        this.posterResourceId = 0; // Indicates no local resource
        this.genre = genre;
    }

    // Constructor for local drawable resource-based posters
    public Movie(String title, int posterResourceId, String genre) {
        this.title = title;
        this.posterUrl = null; // Indicates no URL
        this.posterResourceId = posterResourceId;
        this.genre = genre;
    }

    // Parcelable implementation
    protected Movie(Parcel in) {
        title = in.readString();
        posterUrl = in.readString();
        posterResourceId = in.readInt();
        genre = in.readString();
    }

    public static final Creator<Movie> CREATOR = new Creator<Movie>() {
        @Override
        public Movie createFromParcel(Parcel in) {
            return new Movie(in);
        }

        @Override
        public Movie[] newArray(int size) {
            return new Movie[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(title);
        dest.writeString(posterUrl);
        dest.writeInt(posterResourceId);
        dest.writeString(genre);
    }

    // Getters and Setters (existing)
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public int getPosterResourceId() {
        return posterResourceId;
    }

    public void setPosterResourceId(int posterResourceId) {
        this.posterResourceId = posterResourceId;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}