package com.yourapp.converter.ui.fragments

import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.yourapp.converter.data.repository.CurrencyRepository
import com.yourapp.converter.databinding.FragmentCurrencyBinding
import com.yourapp.converter.ui.viewmodels.CurrencyViewModel
import com.yourapp.converter.ui.viewmodels.ViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CurrencyFragment : Fragment() {
    private lateinit var binding: FragmentCurrencyBinding
    private val viewModel: CurrencyViewModel by viewModels {
        val repository = (requireActivity().application as com.yourapp.converter.ConverterApplication).currencyRepository
        ViewModelFactory(repository)
    }

    private var currentRates: Map<String, Double> = emptyMap()
    private var lastUpdated: Long = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCurrencyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupCurrencySpinners()
        setupInputListener()
        setupButtons()
        loadExchangeRates()

        viewModel.rates.observe(viewLifecycleOwner) { rates ->
            currentRates = rates
            lastUpdated = System.currentTimeMillis()
            updateLastUpdatedText()
            binding.progressBar.visibility = View.GONE
            binding.statusText.visibility = View.GONE
            convertCurrency()
        }

        viewModel.loading.observe(viewLifecycleOwner) { loading ->
            if (loading) {
                binding.progressBar.visibility = View.VISIBLE
                binding.statusText.visibility = View.VISIBLE
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            if (error != null) {
                Toast.makeText(requireContext(), "Error: $error", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupCurrencySpinners() {
        val currencies = CurrencyRepository.COMMON_CURRENCIES
        val currencyNames = currencies.map { code ->
            "$code - ${CurrencyRepository.CURRENCY_NAMES[code] ?: code}"
        }

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, currencyNames)
        binding.spinnerFrom.adapter = adapter
        binding.spinnerTo.adapter = adapter

        binding.spinnerFrom.setSelection(0) // USD
        binding.spinnerTo.setSelection(1)   // EUR

        binding.spinnerFrom.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                convertCurrency()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.spinnerTo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                convertCurrency()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupInputListener() {
        binding.inputAmount.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                convertCurrency()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun convertCurrency() {
        val amountStr = binding.inputAmount.text.toString().trim()
        if (amountStr.isEmpty() || currentRates.isEmpty()) {
            binding.outputAmount.setText("")
            return
        }

        try {
            val amount = amountStr.toDouble()
            val fromCurrency = getSelectedCurrency(binding.spinnerFrom.selectedItemPosition)
            val toCurrency = getSelectedCurrency(binding.spinnerTo.selectedItemPosition)

            val fromRate = currentRates[fromCurrency] ?: 1.0
            val toRate = currentRates[toCurrency] ?: 1.0

            val result = viewModel.convertCurrency(amount, fromRate, toRate)
            binding.outputAmount.setText("%.4f".format(result))
        } catch (e: Exception) {
            binding.outputAmount.setText("Error")
        }
    }

    private fun getSelectedCurrency(position: Int): String {
        return CurrencyRepository.COMMON_CURRENCIES[position]
    }

    private fun setupButtons() {
        binding.btnCopy.setOnClickListener {
            val result = binding.outputAmount.text.toString()
            if (result.isNotEmpty()) {
                val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = android.content.ClipData.newPlainText("currency_result", result)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(requireContext(), "Copied: $result", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadExchangeRates() {
        viewModel.loadRates("USD")
    }

    private fun updateLastUpdatedText() {
        val format = SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault())
        val dateString = format.format(Date(lastUpdated))
        binding.lastUpdated.text = "Last Updated: $dateString"
    }
}
