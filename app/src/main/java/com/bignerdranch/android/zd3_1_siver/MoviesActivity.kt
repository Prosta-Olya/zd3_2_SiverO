package com.bignerdranch.android.zd3_1_siver

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MoviesActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private val movieList = mutableListOf<Movie>()
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies)

        val genre = intent.getStringExtra("genre") ?: "movie"
        val title = intent.getStringExtra("title") ?: "Movies"

        findViewById<TextView>(R.id.toolbar_title).text = title

        recyclerView = findViewById(R.id.recycler_movies)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = MovieAdapter(movieList) { movie ->
            val fragment = MovieDetailFragment.newInstance(movie.imdbID)
            supportFragmentManager.beginTransaction()
                .replace(android.R.id.content, fragment)
                .addToBackStack(null)
                .commit()
        }
        recyclerView.adapter = adapter

        loadMovies(genre)
    }

    private fun loadMovies(query: String) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = OmdbClient.api.searchMovies(query)
                if (response.Response == "True" && !response.Search.isNullOrEmpty()) {
                    runOnUiThread {
                        movieList.clear()
                        movieList.addAll(response.Search)
                        adapter.notifyDataSetChanged()
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                }
            }
        }
    }
}