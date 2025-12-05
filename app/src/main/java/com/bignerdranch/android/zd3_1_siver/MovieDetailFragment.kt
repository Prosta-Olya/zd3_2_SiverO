package com.bignerdranch.android.zd3_1_siver

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MovieDetailFragment : Fragment() {

    companion object {
        fun newInstance(imdbId: String): MovieDetailFragment {
            val fragment = MovieDetailFragment()
            fragment.arguments = Bundle().apply {
                putString("imdbId", imdbId)
            }
            return fragment
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_movie_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val imdbId = arguments?.getString("imdbId") ?: return

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val movie = OmdbClient.api.getMovieById(imdbId)
                activity?.runOnUiThread {
                    view.findViewById<TextView>(R.id.title).text = movie.Title
                    view.findViewById<TextView>(R.id.year).text = movie.Year
                    view.findViewById<TextView>(R.id.genre).text = "Genre: ${movie.Genre}"
                    view.findViewById<TextView>(R.id.director).text = "Director: ${movie.Director}"
                    view.findViewById<TextView>(R.id.plot).text = movie.Plot
                    view.findViewById<TextView>(R.id.rating).text = "IMDb: ${movie.imdbRating}"
                    Glide.with(this@MovieDetailFragment)
                        .load(if (movie.Poster == "N/A") "https://via.placeholder.com/300x450" else movie.Poster)
                        .into(view.findViewById<ImageView>(R.id.poster))
                }
            } catch (e: Exception) {
                // handle
            }
        }
    }
}