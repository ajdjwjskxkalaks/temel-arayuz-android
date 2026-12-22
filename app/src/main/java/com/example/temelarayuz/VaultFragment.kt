package com.example.temelarayuz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.temelarayuz.databinding.FragmentVaultBinding

/**
 * Kaynak Kasası fragment'i.
 * Anonim kaynak kayıtlarını yönetir.
 */
class VaultFragment : Fragment() {

    private lateinit var binding: FragmentVaultBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentVaultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.vaultAddButton.setOnClickListener {
            // Kaynak ekle işlemi
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}
