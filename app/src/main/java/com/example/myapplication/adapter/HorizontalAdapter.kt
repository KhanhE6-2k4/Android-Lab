package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.*

class HorizontalAdapter(private var apps: List<App>) :
    RecyclerView.Adapter<HorizontalAdapter.AppViewHolder>() {

    inner class AppViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val icon: ImageView = view.findViewById(R.id.app_icon)
        private val title: TextView = view.findViewById(R.id.app_title)
        private val subtitle: TextView = view.findViewById(R.id.app_subtitle)

        fun bind(app: App) {
            icon.setImageResource(app.iconResId)
            title.text = app.title
            subtitle.text = "${app.subtitle} • ${app.rating}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_horizontal, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        holder.bind(apps[position])
    }

    override fun getItemCount() = apps.size

    fun updateApps(newApps: List<App>) {
        apps = newApps
        notifyDataSetChanged()
    }
}
