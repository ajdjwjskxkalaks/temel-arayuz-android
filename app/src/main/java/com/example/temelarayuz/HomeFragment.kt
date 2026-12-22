package com.example.temelarayuz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.temelarayuz.databinding.FragmentHomeBinding

/**
 * Ana Sayfa fragment'i.
 * Uygulamanın giriş ekranıdır; öne çıkan içerikler, hızlı erişim kartları
 * ve genel bir bakış sunar.
 */
class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.homeExploreButton.setOnClickListener {
            // Form ekranına geçiş (NavController ile tutarlı navigasyon)
            findNavController().navigate(R.id.formFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}
