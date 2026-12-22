package com.example.temelarayuz

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.temelarayuz.databinding.FragmentSearchResultsBinding
import com.example.temelarayuz.databinding.ItemCardBinding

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
        binding.searchResultsList.adapter = SearchAdapter(requireContext(), emptyList()) { item ->
            val args = Bundle()
            args.putString("itemId", item)
            findNavController().navigate(R.id.detailFragment, args)
        }

        // Arama butonu tıklaması
        binding.searchButton.setOnClickListener {
            val query = binding.searchEditText.text.toString().trim()
            performSearch(query)
        }

        // Arama metni değişimini dinle (Enter/IME_ACTION_SEARCH)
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
        if (query.isEmpty()) {
            binding.searchCount.text = getString(R.string.search_hint)
            binding.searchResultsList.adapter = SearchAdapter(requireContext(), emptyList()) { item ->
                val args = Bundle()
                args.putString("itemId", item)
                findNavController().navigate(R.id.detailFragment, args)
            }
            val emptyView = binding.root.findViewById<View>(R.id.search_empty_state)
            val errorView = binding.root.findViewById<View>(R.id.search_error_state)
            emptyView.visibility = View.GONE
            errorView.visibility = View.GONE
            return
        }

        binding.searchCount.text = getString(R.string.search_searching)
        val emptyView = binding.root.findViewById<View>(R.id.search_empty_state)
        val errorView = binding.root.findViewById<View>(R.id.search_error_state)
        emptyView.visibility = View.GONE
        errorView.visibility = View.GONE

        // Simüle edilmiş arama sonuçları (gerçek uygulama Repository/ViewModel'den gelecek)
        val results = listOf(
            "$query - Sonuç 1",
            "$query - Sonuç 2",
            "$query - Sonuç 3"
        )

        binding.searchCount.text = getString(R.string.search_no_results)
        if (results.isNotEmpty()) {
            binding.searchCount.text = "${results.size} sonuç bulundu"
        }

        binding.searchResultsList.adapter = SearchAdapter(requireContext(), results) { item ->
            val args = Bundle()
            args.putString("itemId", item)
            findNavController().navigate(R.id.detailFragment, args)
        }

        if (results.isEmpty()) {
            emptyView.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }

    /**
     * Arama sonuçları için basit RecyclerView adapter'ı.
     */
    class SearchAdapter(
        private val context: Context,
        private val items: List<String>,
        private val onItemClick: (String) -> Unit
    ) : androidx.recyclerview.widget.RecyclerView.Adapter<SearchAdapter.ViewHolder>() {

        class ViewHolder(val binding: ItemCardBinding) :
            androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val layoutInflater = LayoutInflater.from(parent.context)
            val binding = ItemCardBinding.inflate(layoutInflater, parent, false)
            return ViewHolder(binding)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.binding.itemTitle.text = item
            holder.binding.itemDescription.text = context.getString(R.string.item_description_placeholder)
            holder.binding.itemChevron.setOnClickListener {
                onItemClick(item)
            }
        }

        override fun getItemCount() = items.size
    }
}
