package com.example.authapp.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.authapp.R
import com.example.authapp.data.model.Car

class CarAdapter(private val cars: List<Car>) : RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_car, parent, false)
        return CarViewHolder(view)
    }

    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {
        holder.bind(cars[position])
    }

    override fun getItemCount(): Int = cars.size

    class CarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val brandModel: TextView = itemView.findViewById(R.id.tvBrandModel)
        private val yearCost: TextView = itemView.findViewById(R.id.tvYearCost)
        private val description: TextView = itemView.findViewById(R.id.tvDescription)

        fun bind(car: Car) {
            brandModel.text = "${car.brand} ${car.model}"
            yearCost.text = "${car.year} • ${car.cost} ₽"
            description.text = car.description
        }
    }
}
