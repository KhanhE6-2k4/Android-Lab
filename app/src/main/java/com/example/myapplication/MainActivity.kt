package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.MailAdapter
import com.example.myapplication.model.EmailData

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val emailList = mutableListOf<EmailData>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        recyclerView.addItemDecoration(
            DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        )

        loadEmails()
        recyclerView.adapter = MailAdapter(this, emailList)
    }

    private fun loadEmails() {
        emailList.apply {
            add(EmailData("Amazon", "Your Order Has Shipped", "Your package is on its way and will arrive tomorrow.", "08:15am"))
            add(EmailData("LinkedIn", "New Job Postings Near You", "Xem các cơ hội việc làm mới trong lĩnh vực của bạn.", "11:30am"))
            add(EmailData("Netflix", "A New Episode Is Waiting", "Series yêu thích của bạn vừa ra tập mới.", "14:55pm"))
            add(EmailData("Bảo Hiểm XYZ", "Nhắc Nhở Đóng Phí", "Hóa đơn bảo hiểm hàng tháng của bạn đã đến hạn.", "09:40am"))
            add(EmailData("Medium", "Top stories in Technology", "Những bài viết nổi bật về công nghệ tuần này.", "17:10pm"))
            add(EmailData("Spotify", "Weekly Discover Mix", "Danh sách phát được cá nhân hóa dành cho bạn.", "13:22pm"))
            add(EmailData("Trello", "Updates on Project Alpha", "Team đã cập nhật 5 thẻ mới trong bảng Project Alpha.", "10:00am"))
            add(EmailData("Bank ABC", "Security Alert: Login Detected", "Phát hiện đăng nhập vào tài khoản của bạn lúc 22:15.", "22:18pm"))
            add(EmailData("Alice", "Party Invitation", "Đừng quên tiệc sinh nhật của tôi vào tối thứ Bảy nhé!", "07:35am"))
            add(EmailData("GitHub", "Pull Request Merged", "Pull request #123 của bạn đã được merge vào main.", "19:05pm"))
            add(EmailData("Duolingo", "Keep up your streak!", "Hãy học tiếng Anh ngay hôm nay để không bị mất streak!", "06:00am"))
            add(EmailData("Reddit", "Trending on r/AndroidDev", "Xem các thảo luận hot nhất về lập trình Android.", "15:45pm"))
            add(EmailData("Zoom", "Meeting Scheduled", "Cuộc họp 'Demo Sản Phẩm' đã được lên lịch lúc 14:00.", "11:00am"))
            add(EmailData("Coursera", "Course Enrollment Confirmation", "Bạn đã đăng ký thành công khóa học 'Data Science'.", "21:30pm"))
            add(EmailData("Travel Agency", "Flight Booking Confirmed", "Chi tiết chuyến bay Hà Nội - Hồ Chí Minh của bạn.", "12:05pm"))
        }
    }
}
