package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.model.*
import com.example.myapplication.adapter.MainAdapter


class ForYouFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ) = inflater.inflate(R.layout.fragment_for_you, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.for_you_recyclerview)

        // Dữ liệu
        val suggestedApps = listOf(
            App("Discord - Trò chuyện . Vui chơi", "Nhóm giao lưu vui vẻ", 4.8, "624 MB", R.drawable.ic_launcher_foreground),
            App("Chat GPT", "Nền tảng AI", 4.8, "339 MB", R.drawable.ic_launcher_foreground),
            App("Nghịch Thủy Hàn", "Nhập vai", 4.9, "231 MB", R.drawable.ic_launcher_foreground),
            App("Claude", "Nền tảng AI", 4.7, "", R.drawable.ic_launcher_foreground),
            App("Xanh SM: Đặt xe điện", "Du lịch và địa phương", 4.6, "", R.drawable.ic_launcher_foreground),
            App("UNIQLO VN", "Mua sắm . Nhà bán lẻ", 4.2, "", R.drawable.ic_launcher_foreground),
            App("Discord - Trò chuyện . Vui chơi", "Nhóm giao lưu vui vẻ", 4.8, "624 MB", R.drawable.ic_launcher_foreground),
            App("Chat GPT", "Nền tảng AI", 4.8, "339 MB", R.drawable.ic_launcher_foreground),
            App("Nghịch Thủy Hàn", "Nhập vai", 4.9, "231 MB", R.drawable.ic_launcher_foreground),
            App("Claude", "Nền tảng AI", 4.7, "", R.drawable.ic_launcher_foreground),
            App("Xanh SM: Đặt xe điện", "Du lịch và địa phương", 4.6, "", R.drawable.ic_launcher_foreground),
            App("UNIQLO VN", "Mua sắm . Nhà bán lẻ", 4.2, "", R.drawable.ic_launcher_foreground)
        )

        val recommendedApps = listOf(
            App("Nghịch Thủy Hàn", "Nhập vai", 4.9, "231 MB", R.drawable.ic_launcher_foreground),
            App("Claude", "Nền tảng AI", 4.7, "", R.drawable.ic_launcher_foreground),
            App("Xanh SM: Đặt xe điện", "Du lịch và địa phương", 4.6, "", R.drawable.ic_launcher_foreground),
            App("Nghịch Thủy Hàn", "Nhập vai", 4.9, "231 MB", R.drawable.ic_launcher_foreground),
            App("Claude", "Nền tảng AI", 4.7, "", R.drawable.ic_launcher_foreground),
            App("Xanh SM: Đặt xe điện", "Du lịch và địa phương", 4.6, "", R.drawable.ic_launcher_foreground),
            App("UNIQLO VN", "Mua sắm . Nhà bán lẻ", 4.2, "", R.drawable.ic_launcher_foreground)
        )

        // Sections
        val sections = listOf(
            AppSection("Suggested for you", false, suggestedApps),
            AppSection("Recommended for you", false, recommendedApps),
            AppSection("New Releases", false, recommendedApps),
            AppSection("Trending Apps", false, suggestedApps),
            AppSection("Discounts", false, recommendedApps)
        )

        val adapter = MainAdapter(sections)

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter
    }
}
