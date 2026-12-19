package com.example.temelarayuz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.temelarayuz.databinding.FragmentSearchResultsBinding

/**
 * Arama sonuçları ekranı fragment'i.
 * RecyclerView ile sonuç listesi gösterilir; sonuç yoksa view_empty_state,
 * hata varsa view_error_state gösterilir.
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

        // RecyclerView yapılandırması
        binding.searchResultsList.layoutManager = LinearLayoutManager(requireContext())
        // Adapter buraya atanacak: binding.searchResultsList.adapter = SearchAdapter()

        // Arama metni değişimini dinle
        binding.searchEditText.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH) {
                performSearch(binding.searchEditText.text.toString())
                true
            } else {
                false
            }
        }
    }

    private fun performSearch(query: String) {
        if (query.isEmpty()) {
            binding.searchCount.text = getString(R.string.search_hint)
            return
        }

        binding.searchCount.text = getString(R.string.search_searching)

        // Burada Repository/ViewModel üzerinden arama yapılır
        // Sonuçlara göre:
        // - binding.searchEmptyState.visibility = View.VISIBLE / View.GONE
        // - binding.searchErrorState.visibility = View.VISIBLE / View.GONE
        // - binding.searchResultsList.adapter = SearchAdapter(results)
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}
