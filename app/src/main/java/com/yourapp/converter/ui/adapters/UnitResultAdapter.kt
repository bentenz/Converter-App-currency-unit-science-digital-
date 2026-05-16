package com.yourapp.converter.ui.adapters

import android.content.ClipboardManager
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.yourapp.converter.databinding.ItemUnitResultBinding
import com.yourapp.converter.utils.UnitConversionHelper
import kotlin.math.round

class UnitResultAdapter : RecyclerView.Adapter<UnitResultAdapter.UnitResultViewHolder>() {
    private var results = listOf<UnitConversionHelper.ConversionResult>()

    fun submitList(newResults: List<UnitConversionHelper.ConversionResult>) {
        results = newResults
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UnitResultViewHolder {
        val binding = ItemUnitResultBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UnitResultViewHolder(binding, parent.context)
    }

    override fun onBindViewHolder(holder: UnitResultViewHolder, position: Int) {
        holder.bind(results[position])
    }

    override fun getItemCount() = results.size

    inner class UnitResultViewHolder(
        private val binding: ItemUnitResultBinding,
        private val context: Context
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(result: UnitConversionHelper.ConversionResult) {
            binding.unitName.text = result.unit
            binding.unitSymbol.text = result.symbol

            val formattedValue = if (result.value >= 1000 || result.value < 0.0001) {
                "%.4e".format(result.value)
            } else {
                val rounded = round(result.value * 1000000) / 1000000
                rounded.toString()
            }

            binding.resultValue.text = formattedValue

            binding.btnCopyResult.setOnClickListener {
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = android.content.ClipData.newPlainText("result", formattedValue)
                clipboard.setPrimaryClip(clip)
                // Show toast
                android.widget.Toast.makeText(context, "Copied: $formattedValue ${result.symbol}", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
}
