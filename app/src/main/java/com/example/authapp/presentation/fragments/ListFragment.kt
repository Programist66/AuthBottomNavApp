package com.example.authapp.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.authapp.R
import com.example.authapp.data.model.Car
import com.example.authapp.presentation.adapters.CarAdapter

class ListFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView = view.findViewById<RecyclerView>(R.id.rvCars)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val cars = listOf(
            Car("Toyota", "Camry", 2022, "Надёжный седан", 2_500_000, 0),
            Car("BMW", "X5", 2021, "Премиум внедорожник", 5_800_000, 0),
            Car("Lada", "Vesta", 2023, "Бюджетный вариант", 1_200_000, 0),
            Car("Tesla", "Model 3", 2022, "Электроседан", 4_500_000, 0)
        )
        recyclerView.adapter = CarAdapter(cars)
    }
}
