package com.yourapp.converter.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.yourapp.converter.databinding.FragmentAboutBinding

class AboutFragment : Fragment() {
    private lateinit var binding: FragmentAboutBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAboutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAboutContent()
    }

    private fun setupAboutContent() {
        binding.appVersion.text = "1.0"
        binding.appDescription.text = "aplikasi konverter serbaguna yang mencakup konversi Mata Uang, Satuan, Sains, dan Digital. Aplikasi ini dibangun dengan sepenuh hati oleh Adrian Ramadhan, Farid Nugraha, dan Muhammad Nur Fahrurroji Assyidiq."
    }
}
