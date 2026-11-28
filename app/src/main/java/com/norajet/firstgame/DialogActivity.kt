package com.norajet.firstgame

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class DialogActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dialog)
        findViewById<Button>(R.id.btnShowDialog).setOnClickListener {
            showCustomDialog()
        }
        showCustomDialog()
    }
    private fun showCustomDialog() {
        val view = layoutInflater.inflate(R.layout.dialog_custom, null)
        val dialog = AlertDialog.Builder(this)
            .setView(view)
            .create()

        view.findViewById<Button>(R.id.btnCancel).setOnClickListener {
            dialog.dismiss()
        }

        view.findViewById<Button>(R.id.btnOk).setOnClickListener {
            val username = view.findViewById<EditText>(R.id.etUsername).text.toString()
            val password = view.findViewById<EditText>(R.id.etPassword).text.toString()
            Toast.makeText(this, "用户名：$username  密码：$password", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}