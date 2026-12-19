package com.example.temelarayuz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.temelarayuz.databinding.FragmentDetailBinding

/**
 * İçerik detay ekranı fragment'i.
 * nav_graph.xml içinde `itemId` argümanı ile hangi içeriğin gösterileceği iletilir.
 */
class DetailFragment : Fragment() {

    private lateinit var binding: FragmentDetailBinding

    // nav_graph.xml'deki argument'ı güvenli şekilde al
    private val args: DetailFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // itemId argümanına göre veriyi yükle
        val itemId = args.itemId
        if (itemId != null) {
            loadDetail(itemId)
        }

        binding.detailSaveButton.setOnClickListener {
            // Kaydet işlemi
        }

        binding.detailShareButton.setOnClickListener {
            // Paylaş işlemi
        }
    }

    private fun loadDetail(itemId: String) {
        // Burada Repository/ViewModel üzerinden veri yüklenecek
        binding.detailTitle.text = "Detay: $itemId"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // ViewBinding referansını temizle (bellek sızıntısı önlemi)
        // binding = null  // lateinit olduğu için null atanamaz; istenirse nullable yapılabilir
    }
}
