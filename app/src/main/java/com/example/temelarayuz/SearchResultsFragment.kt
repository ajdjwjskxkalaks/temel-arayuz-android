package com.example.temelarayuz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.temelarayuz.databinding.FragmentSearchResultsBinding

/**
 * Radar ekranı fragment'i.
 * Erken uyarı taraması ve RSS akışı sonuçlarını gösterir.
 */
class SearchResultsFragment : Fragment() {

    private lateinit var binding: FragmentSearchResultsBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSearchResultsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Tara butonu
        binding.searchButton.setOnClickListener {
            val query = binding.searchEditText.text.toString().trim()
            performSearch(query)
        }

        binding.searchEditText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH) {
                performSearch(binding.searchEditText.text.toString().trim())
                true
            } else {
                false
            }
        }
    }

    private fun performSearch(query: String) {
        if (query.isEmpty()) return

        binding.searchCount.text = getString(R.string.search_searching)
        binding.searchEmptyState.visibility = android.view.View.GONE
        binding.searchErrorState.visibility = android.view.View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}
