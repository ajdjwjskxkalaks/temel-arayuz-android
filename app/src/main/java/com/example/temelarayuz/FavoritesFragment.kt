package com.example.temelarayuz

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.temelarayuz.databinding.FragmentFavoritesBinding
import com.example.temelarayuz.databinding.ItemCardBinding

/**
 * Favoriler fragment'i.
 * Kullanıcının favorilerlediği içeriğin listelendiği ekran.
 */
class FavoritesFragment : Fragment() {

    private lateinit var binding: FragmentFavoritesBinding
    private val favorites = mutableListOf<String>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): android.view.View {
        binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: android.view.View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // RecyclerView yapılandırması
        binding.favoritesList.layoutManager = LinearLayoutManager(requireContext())
        binding.favoritesList.adapter = FavoritesAdapter(requireContext(), favorites) { item ->
            val args = Bundle()
            args.putString("itemId", item)
            findNavController().navigate(R.id.detailFragment, args)
        }

        // Boş / dolu durum güncellemesi
        updateEmptyState()

        binding.favoritesEmptyButton.setOnClickListener {
            // Boş durumda arama ekranına geçiş
            findNavController().navigate(R.id.searchResultsFragment)
        }
    }

    private fun updateEmptyState() {
        val isEmpty = favorites.isEmpty()
        binding.favoritesEmptyState.visibility = if (isEmpty) android.view.View.VISIBLE else android.view.View.GONE
        binding.favoritesList.visibility = if (isEmpty) android.view.View.GONE else android.view.View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }

    /**
     * Favoriler listesini günceller ve boş/dolu durumu yeniden değerlendirir.
     */
    fun setFavorites(newFavorites: List<String>) {
        favorites.clear()
        favorites.addAll(newFavorites)
        (binding.favoritesList.adapter as? FavoritesAdapter)?.notifyDataSetChanged()
        updateEmptyState()
    }

    /**
     * Bir öğeyi favorilere ekler veya çıkarır.
     */
    fun toggleFavorite(item: String) {
        if (favorites.contains(item)) {
            favorites.remove(item)
        } else {
            favorites.add(item)
        }
        (binding.favoritesList.adapter as? FavoritesAdapter)?.notifyDataSetChanged()
        updateEmptyState()
    }

    /**
     * BasitRecyclerView adapter'ı.
     */
    class FavoritesAdapter(
        private val context: Context,
        private val items: List<String>,
        private val onItemClick: (String) -> Unit
    ) : androidx.recyclerview.widget.RecyclerView.Adapter<FavoritesAdapter.ViewHolder>() {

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
