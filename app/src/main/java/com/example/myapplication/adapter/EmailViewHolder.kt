package com.example.myapplication.adapter

import android.view.View
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R

class MailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val icon: TextView = itemView.findViewById(R.id.tvIcon)
    val sender: TextView = itemView.findViewById(R.id.tvEmailSender)
    val emailTitle: TextView = itemView.findViewById(R.id.tvEmailTitle)
    val emailDetails: TextView = itemView.findViewById(R.id.tvEmailDetails)
    val emailTime: TextView = itemView.findViewById(R.id.tvEmailTime)
    val favorite: ImageView = itemView.findViewById(R.id.ivFavorite)
    val layout: RelativeLayout = itemView.findViewById(R.id.layout)
}