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
import com.yourapp.converter.databinding.FragmentScienceBinding
import com.yourapp.converter.ui.adapters.UnitResultAdapter
import com.yourapp.converter.ui.viewmodels.UnitConversionViewModel

class ScienceFragment : Fragment() {
    private lateinit var binding: FragmentScienceBinding
    private val viewModel: UnitConversionViewModel by viewModels()
    private val adapter = UnitResultAdapter()

    private val categories = mapOf(
        "Pressure" to listOf("Pascal", "Kilopascal", "Bar", "Atmosphere", "PSI", "mmHg"),
        "Energy" to listOf("Joule", "Kilojoule", "Calorie", "Kilocalorie", "Watt-hour", "Kilowatt-hour", "Electron Volt"),
        "Speed" to listOf("Meter per second", "Kilometer per hour", "Mile per hour", "Foot per second", "Knot"),
        "Force" to listOf("Newton", "Kilonewton", "Pound-force", "Dyne")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentScienceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupTypeSpinner()
        setupRecyclerView()
        setupInputListener()

        viewModel.results.observe(viewLifecycleOwner) { results ->
            adapter.submitList(results)
        }
    }

    private fun setupTypeSpinner() {
        val typeAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, categories.keys.toList())
        binding.spinnerScienceType.adapter = typeAdapter

        binding.spinnerScienceType.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                val type = categories.keys.toList()[position]
                val units = categories[type] ?: emptyList()
                updateUnitSpinner(units)
                binding.inputScienceValue.setText("")
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        })

        binding.spinnerScienceType.setSelection(0)
    }

    private fun updateUnitSpinner(units: List<String>) {
        val unitAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, units)
        binding.spinnerScienceFromUnit.adapter = unitAdapter
    }

    private fun setupRecyclerView() {
        binding.recyclerViewScienceResults.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewScienceResults.adapter = adapter
    }

    private fun setupInputListener() {
        binding.inputScienceValue.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                convertUnits()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun convertUnits() {
        val valueStr = binding.inputScienceValue.text.toString().trim()
        if (valueStr.isEmpty()) {
            adapter.submitList(emptyList())
            return
        }

        try {
            val value = valueStr.toDouble()
            val type = categories.keys.toList()[binding.spinnerScienceType.selectedItemPosition]
            val selectedUnit = binding.spinnerScienceFromUnit.selectedItem.toString()
            val units = categories[type] ?: emptyList()

            viewModel.convertUnits(value, selectedUnit, type, units)
        } catch (e: Exception) {
            adapter.submitList(emptyList())
        }
    }
}
