package com.desafio06.currencyconverter.ui.converter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.desafio06.currencyconverter.R
import com.desafio06.currencyconverter.adapter.ConversionResultAdapter
import com.desafio06.currencyconverter.adapter.SelectedCurrencyAdapter
import com.desafio06.currencyconverter.databinding.FragmentConverterBinding
import com.desafio06.currencyconverter.model.CurrencyList
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class ConverterFragment : Fragment() {

    private var _binding: FragmentConverterBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ConverterViewModel by viewModels()
    private lateinit var resultAdapter: ConversionResultAdapter
    private lateinit var selectedAdapter: SelectedCurrencyAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConverterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupAdapters()
        setupListeners()
        observeViewModel()
    }

    private fun setupAdapters() {
        // Adapter para resultados
        resultAdapter = ConversionResultAdapter()
        binding.rvResults.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = resultAdapter
        }

        // Adapter para moedas de destino selecionadas
        selectedAdapter = SelectedCurrencyAdapter { code ->
            viewModel.removeToCurrency(code)
        }
        binding.rvSelectedCurrencies.apply {
            layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            adapter = selectedAdapter
        }
    }

    private fun setupListeners() {
        // Botão selecionar moeda de origem
        binding.btnFromCurrency.setOnClickListener {
            showCurrencyPickerDialog(isFrom = true)
        }

        // Botão adicionar moeda de destino
        binding.btnAddCurrency.setOnClickListener {
            showCurrencyPickerDialog(isFrom = false)
        }

        // Botão converter
        binding.btnConvert.setOnClickListener {
            val amountText = binding.etAmount.text.toString()
            if (amountText.isBlank() || amountText.toDoubleOrNull() == null) {
                binding.tilAmount.error = "Digite um valor válido"
                return@setOnClickListener
            }
            binding.tilAmount.error = null
            viewModel.convert(amountText.toDouble())
        }

        // Botão inverter moedas
        binding.btnSwap.setOnClickListener {
            val results = (viewModel.uiState.value as? ConverterUiState.Success)?.results
            if (results != null && results.isNotEmpty()) {
                val firstTarget = results[0].toCurrency
                viewModel.setFromCurrency(firstTarget)
                Toast.makeText(context, "Moeda base alterada para $firstTarget", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun showCurrencyPickerDialog(isFrom: Boolean) {
        val currencies = CurrencyList.currencies
        val items = currencies.map { "${it.flag} ${it.code} - ${it.name}" }.toTypedArray()

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(if (isFrom) "Selecione a moeda de origem" else "Adicionar moeda de destino")
            .setItems(items) { _, which ->
                val selected = currencies[which].code
                if (isFrom) {
                    viewModel.setFromCurrency(selected)
                } else {
                    viewModel.addToCurrency(selected)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun observeViewModel() {
        viewModel.fromCurrency.observe(viewLifecycleOwner) { code ->
            val currency = CurrencyList.getByCode(code)
            binding.btnFromCurrency.text = "${currency?.flag ?: "🌍"} $code"
        }

        viewModel.toCurrencies.observe(viewLifecycleOwner) { codes ->
            selectedAdapter.submitList(codes.toList())
        }

        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is ConverterUiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.rvResults.visibility = View.GONE
                    binding.tvError.visibility = View.GONE
                }
                is ConverterUiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.rvResults.visibility = View.VISIBLE
                    binding.tvError.visibility = View.GONE
                    resultAdapter.submitList(state.results)
                }
                is ConverterUiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.rvResults.visibility = View.GONE
                    binding.tvError.visibility = View.VISIBLE
                    binding.tvError.text = state.message
                }
                is ConverterUiState.Idle -> {
                    binding.progressBar.visibility = View.GONE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
