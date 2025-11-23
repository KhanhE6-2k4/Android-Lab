package com.example.myapplication.adapter


import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.ViewGroup
import com.example.myapplication.R
import com.example.myapplication.model.EmailData
import java.util.*

class MailAdapter(
    private val context: Context,
    private val emailList: List<EmailData>
) : RecyclerView.Adapter<MailViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.mail_item, parent, false)
        return MailViewHolder(view)
    }

    override fun onBindViewHolder(holder: MailViewHolder, position: Int) {
        val email = emailList[position]

        holder.icon.text = email.sender.substring(0, 1)
        holder.sender.text = email.sender
        holder.emailTitle.text = email.title
        holder.emailDetails.text = email.details
        holder.emailTime.text = email.time

        val random = Random()
        val color = Color.argb(
            255,
            random.nextInt(256),
            random.nextInt(256),
            random.nextInt(256)
        )
        (holder.icon.background as GradientDrawable).setColor(color)

        holder.favorite.setOnClickListener {
            if (holder.favorite.colorFilter != null) {
                holder.favorite.clearColorFilter()
            } else {
                holder.favorite.setColorFilter(
                    ContextCompat.getColor(context, R.color.colorOrange)
                )
            }
        }

        holder.layout.setOnClickListener {
            // Không mở detail, có thể thêm Toast nếu muốn
        }
    }

    override fun getItemCount(): Int = emailList.size
}
