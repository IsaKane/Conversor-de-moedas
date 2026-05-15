package com.desafio06.currencyconverter.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.desafio06.currencyconverter.databinding.ItemConversionResultBinding
import com.desafio06.currencyconverter.model.ConversionResult
import com.desafio06.currencyconverter.model.CurrencyList
import java.text.NumberFormat
import java.util.Locale

class ConversionResultAdapter :
    ListAdapter<ConversionResult, ConversionResultAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemConversionResultBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(private val binding: ItemConversionResultBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(result: ConversionResult) {
            val flag = CurrencyList.getFlag(result.toCurrency)
            val name = CurrencyList.getName(result.toCurrency)

            binding.tvCurrencyFlag.text = flag
            binding.tvCurrencyCode.text = result.toCurrency
            binding.tvCurrencyName.text = name

            val formatter = NumberFormat.getNumberInstance(Locale("pt", "BR")).apply {
                minimumFractionDigits = 2
                maximumFractionDigits = 2
            }

            binding.tvConvertedAmount.text = formatter.format(result.toAmount)
            binding.tvRate.text = "1 ${result.fromCurrency} = ${formatter.format(result.rate)} ${result.toCurrency}"
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ConversionResult>() {
        override fun areItemsTheSame(oldItem: ConversionResult, newItem: ConversionResult) =
            oldItem.toCurrency == newItem.toCurrency

        override fun areContentsTheSame(oldItem: ConversionResult, newItem: ConversionResult) =
            oldItem == newItem
    }
}
