package com.example.authapp.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import com.example.authapp.R
import com.example.authapp.presentation.viewmodel.CalculatorViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class CalculatorFragment : Fragment() {

    private val viewModel: CalculatorViewModel by viewModel()
    private lateinit var etExpression: EditText
    private lateinit var tvResult: TextView

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_calculator, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        etExpression = view.findViewById(R.id.etExpression)
        tvResult = view.findViewById(R.id.tvResult)

        viewModel.result.observe(viewLifecycleOwner, Observer { result ->
            tvResult.text = "Результат: $result"
        })
        viewModel.error.observe(viewLifecycleOwner, Observer { error ->
            tvResult.text = error ?: ""
        })

        view.findViewById<Button>(R.id.btnEvaluate).setOnClickListener {
            val expr = etExpression.text.toString()
            if (expr.isNotBlank()) {
                viewModel.evaluateExpression(expr)
            } else {
                tvResult.text = "Введите выражение"
            }
        }
    }
}
