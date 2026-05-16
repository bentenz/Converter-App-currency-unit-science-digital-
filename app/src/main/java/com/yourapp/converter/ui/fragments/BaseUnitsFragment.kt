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
import com.yourapp.converter.databinding.FragmentBaseUnitsBinding
import com.yourapp.converter.ui.adapters.UnitResultAdapter
import com.yourapp.converter.ui.viewmodels.UnitConversionViewModel

class BaseUnitsFragment : Fragment() {
    private lateinit var binding: FragmentBaseUnitsBinding
    private val viewModel: UnitConversionViewModel by viewModels()
    private val adapter = UnitResultAdapter()

    private val categories = mapOf(
        "Length" to listOf("Meter", "Kilometer", "Centimeter", "Millimeter", "Mile", "Yard", "Foot", "Inch"),
        "Weight" to listOf("Kilogram", "Gram", "Milligram", "Pound", "Ounce", "Ton"),
        "Temperature" to listOf("Celsius", "Fahrenheit", "Kelvin"),
        "Area" to listOf("Square Meter", "Square Kilometer", "Square Centimeter", "Square Mile", "Square Yard", "Square Foot", "Hectare", "Acre")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentBaseUnitsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupCategorySpinner()
        setupRecyclerView()
        setupInputListener()

        viewModel.results.observe(viewLifecycleOwner) { results ->
            adapter.submitList(results)
        }
    }

    private fun setupCategorySpinner() {
        val categoryAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories.keys.toList())
        binding.spinnerCategory.adapter = categoryAdapter

        binding.spinnerCategory.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                val category = categories.keys.toList()[position]
                val units = categories[category] ?: emptyList()
                updateUnitSpinner(units)
                binding.inputValue.setText("")
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        })

        // Set default category
        binding.spinnerCategory.setSelection(0)
    }

    private fun updateUnitSpinner(units: List<String>) {
        val unitAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, units)
        binding.spinnerFromUnit.adapter = unitAdapter
    }

    private fun setupRecyclerView() {
        binding.recyclerViewResults.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewResults.adapter = adapter
    }

    private fun setupInputListener() {
        binding.inputValue.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                convertUnits()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun convertUnits() {
        val valueStr = binding.inputValue.text.toString().trim()
        if (valueStr.isEmpty()) {
            adapter.submitList(emptyList())
            return
        }

        try {
            val value = valueStr.toDouble()
            val category = categories.keys.toList()[binding.spinnerCategory.selectedItemPosition]
            val selectedUnit = binding.spinnerFromUnit.selectedItem.toString()
            val units = categories[category] ?: emptyList()

            viewModel.convertUnits(value, selectedUnit, category, units)
        } catch (e: Exception) {
            adapter.submitList(emptyList())
        }
    }
}
