package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)

        val tabTitles = listOf("For You", "Top Charts", "Other Devices", "Kids")

        // Thêm tab vào
        tabTitles.forEach { title ->
            tabLayout.addTab(tabLayout.newTab().setText(title))
        }

        // Load fragment mặc định tab đầu
        replaceFragment(ForYouFragment())

        // Click tab -> load fragment tương ứng
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                val fragment: Fragment = when(tab.position) {
                    0 -> ForYouFragment()         // Có dữ liệu
                    1,2,3 -> EmptyFragment()      // Các tab này để trống
                    else -> EmptyFragment()
                }
                replaceFragment(fragment)
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
