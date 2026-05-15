package com.desafio06.currencyconverter.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.desafio06.currencyconverter.databinding.ItemSelectedCurrencyBinding
import com.desafio06.currencyconverter.model.CurrencyList

class SelectedCurrencyAdapter(private val onRemove: (String) -> Unit) :
    ListAdapter<String, SelectedCurrencyAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSelectedCurrencyBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), onRemove)
    }

    class ViewHolder(private val binding: ItemSelectedCurrencyBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(code: String, onRemove: (String) -> Unit) {
            binding.tvCurrencyChip.text = "${CurrencyList.getFlag(code)} $code"
            binding.btnRemove.setOnClickListener { onRemove(code) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String) = oldItem == newItem
        override fun areContentsTheSame(oldItem: String, newItem: String) = oldItem == newItem
    }
}
