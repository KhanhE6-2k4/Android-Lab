package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    private lateinit var listView: ListView
    private val users = mutableListOf<User>()
    private lateinit var adapter: UserAdapter

    private lateinit var etName: EditText

    private lateinit var etStudentNumber: EditText

    private lateinit var btnAdd: Button

    private lateinit var btnUpdate: Button

    private var selectedIdx: Int = -1 // Lưu vị trí đang chọn (-1 -> không chọn item nào (không tính item rỗng)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etStudentNumber = findViewById(R.id.etStudentNumber)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        listView = findViewById(R.id.listView)

        // Ban đầu cả 2 nút disable
        btnAdd.isEnabled = false
        btnUpdate.isEnabled = false

        // Item rỗng -> click vào đây để có thể add được (nút add được enable, update -> disable)
        users.add(0, User("", "")) // item đặc biệt

        // Các item chứa thông tin sinh viên, click vào đây thì add -> disable, update -> enable
        users.add(User("Nguyễn Văn A", "20220001"))
        users.add(User("Trần Thị B", "20220002"))
        users.add(User("Lê Văn C", "20220003" ))

        adapter = UserAdapter(this, users) { user, pos ->
            // Hiển thị dialog xác nhận
            AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc chắn muốn xóa ${user.name}?")
                .setPositiveButton("Xóa") { dialog, _ ->
                    adapter.removeAt(pos)
                    dialog.dismiss()
                }
                .show()
        }
        listView.adapter = adapter

        // Chọn item trong listView
        listView.setOnItemClickListener { _, _, position, _ ->
            val user = users[position]

            if (position == 0) {
                etName.text.clear()
                etStudentNumber.text.clear()

                btnAdd.isEnabled = true
                btnUpdate.isEnabled = false

                selectedIdx = -1
            } else {
                etName.setText(user.name)
                etStudentNumber.setText(user.studentNumber)
                selectedIdx = position

                btnAdd.isEnabled = false
                btnUpdate.isEnabled = true
                selectedIdx = position
            }
        }

        btnAdd.setOnClickListener {
            val name = etName.text.toString().trim()
            val studentNumber = etStudentNumber.text.toString().trim()

            if (name.isEmpty() || studentNumber.isEmpty()) {
                Toast.makeText(this, "Nhập đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Kiểm tra mã số sinh viên đã tồn tại hay chưa
            val exits = users.any {it.studentNumber == studentNumber}
            if (exits) {
                Toast.makeText(this, "MSSV đã tồn tại", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            users.add(User(name, studentNumber))
            adapter.notifyDataSetChanged()

            etName.text.clear()
            etStudentNumber.text.clear()
            btnAdd.isEnabled = false
        }

        btnUpdate.setOnClickListener {
            if (selectedIdx != -1) {
                val user = users[selectedIdx]
                val name = etName.text.toString().trim()
                val studentNumber = etStudentNumber.text.toString().trim()

                if (user.name != name || user.studentNumber != studentNumber) {
                    var exists = false
                    for ((index, u) in users.withIndex()) {
                        if (index != selectedIdx && u.studentNumber == studentNumber) {
                            exists = true
                            break
                        }
                    }
                    if (exists) {
                        Toast.makeText(this, "MSSV đã tồn tại", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    user.name = name
                    user.studentNumber = studentNumber
                    adapter.notifyDataSetChanged()
                }
            }
            // Reset
            etName.text.clear()
            etStudentNumber.text.clear()
            selectedIdx = -1
            btnAdd.isEnabled = false
            btnUpdate.isEnabled = false
        }

    }
}