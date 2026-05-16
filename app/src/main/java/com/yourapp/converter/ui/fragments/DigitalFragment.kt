package com.yourapp.converter.ui.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.yourapp.converter.databinding.FragmentDigitalBinding
import com.yourapp.converter.ui.adapters.UnitResultAdapter
import com.yourapp.converter.ui.viewmodels.UnitConversionViewModel

class DigitalFragment : Fragment() {
    private lateinit var binding: FragmentDigitalBinding
    private val viewModel: UnitConversionViewModel by viewModels()
    private val adapter = UnitResultAdapter()

    private val digitalUnits = listOf(
        "Byte", "Kilobyte", "Megabyte", "Gigabyte", "Terabyte", "Petabyte",
        "Bit", "Kilobit", "Megabit", "Gigabit"
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDigitalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupUnitSpinner()
        setupRecyclerView()
        setupInputListener()

        viewModel.results.observe(viewLifecycleOwner) { results ->
            adapter.submitList(results)
        }
    }

    private fun setupUnitSpinner() {
        val unitAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, digitalUnits)
        binding.spinnerDigitalFromUnit.adapter = unitAdapter
        binding.spinnerDigitalFromUnit.setSelection(0)
    }

    private fun setupRecyclerView() {
        binding.recyclerViewDigitalResults.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewDigitalResults.adapter = adapter
    }

    private fun setupInputListener() {
        binding.inputDigitalValue.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                convertUnits()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun convertUnits() {
        val valueStr = binding.inputDigitalValue.text.toString().trim()
        if (valueStr.isEmpty()) {
            adapter.submitList(emptyList())
            return
        }

        try {
            val value = valueStr.toDouble()
            val selectedUnit = binding.spinnerDigitalFromUnit.selectedItem.toString()
            viewModel.convertUnits(value, selectedUnit, "Digital Storage", digitalUnits)
        } catch (e: Exception) {
            adapter.submitList(emptyList())
        }
    }
}
