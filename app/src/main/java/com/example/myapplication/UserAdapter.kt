package com.example.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
//import androidx.recyclerview.widget.RecyclerView.ViewHolder

class UserAdapter (
    private val context: Context,
    private val users: MutableList<User>,
    private val onDelete: (User, Int) -> Unit // thêm callback
) : BaseAdapter() {

    override fun getCount(): Int = users.size

    override fun getItem(position: Int): Any = users[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View? {

        if (position == 0) {
            val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_add_new, parent, false)
            return view
        }
        // position > 0 -> item thường
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            // Inflate layout moi
            view = LayoutInflater.from(context).inflate(R.layout.item_user, parent, false)
            holder = ViewHolder(
                tvName = view.findViewById(R.id.tvName),
                tvStudentNumber = view.findViewById(R.id.tvStudentNumber),
                btnDelete = view.findViewById(R.id.btnDelete)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }
        val user = users[position]
        holder.tvName.text = user.name
        holder.tvStudentNumber.text = user.studentNumber

        holder.btnDelete.setOnClickListener {
            onDelete(user, position)
        }

        return view
    }

    fun removeAt(position: Int) {
        users.removeAt(position)
        notifyDataSetChanged()
    }

    private data class ViewHolder (
        val tvName: TextView,
        val tvStudentNumber: TextView,
        val btnDelete: ImageButton
    )

}