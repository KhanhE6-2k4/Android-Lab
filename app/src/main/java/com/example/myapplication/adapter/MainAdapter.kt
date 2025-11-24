package com.example.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.model.*
import androidx.recyclerview.widget.GridLayoutManager

class MainAdapter(private val sections: List<AppSection>) :
    RecyclerView.Adapter<MainAdapter.SectionViewHolder>() {

    private val viewPool = RecyclerView.RecycledViewPool() // reuse pool cho inner RecyclerView

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_section_horizontal, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        holder.bind(sections[position])
    }

    override fun getItemCount() = sections.size

    inner class SectionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val titleTextView: TextView = view.findViewById(R.id.section_title_prefix)
        private val sponsoredLabel: TextView = view.findViewById(R.id.label_sponsored)
        private val horizontalRecyclerView: RecyclerView = view.findViewById(R.id.horizontal_recyclerview)
        private var horizontalAdapter: HorizontalAdapter? = null

        fun bind(section: AppSection) {
            titleTextView.text = section.title
            sponsoredLabel.isVisible = section.isSponsored

            if (horizontalAdapter == null) {
                horizontalAdapter = HorizontalAdapter(section.apps)
//
                horizontalRecyclerView.layoutManager = if (section.title == "Suggested for you" || section.title == "Trending Apps") {
                    GridLayoutManager(itemView.context, 3, GridLayoutManager.HORIZONTAL, false)
                } else {
                    LinearLayoutManager(itemView.context, LinearLayoutManager.HORIZONTAL, false)
                }


                GridLayoutManager(itemView.context, 3, GridLayoutManager.HORIZONTAL, false)
                horizontalRecyclerView.adapter = horizontalAdapter
                horizontalRecyclerView.setRecycledViewPool(viewPool)
            } else {
                horizontalAdapter?.updateApps(section.apps)
            }
        }
    }
}
