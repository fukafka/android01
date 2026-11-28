package com.norajet.firstgame

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.util.TypedValue
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast

class MenuTestActivity : Activity() {

    private lateinit var tvTest: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_test)
        tvTest = findViewById(R.id.tvTest)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.option_menu, menu)
        return true
    }

    //处理菜单点击
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.fontSmall -> tvTest.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f)//小
            R.id.fontMedium -> tvTest.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)//中
            R.id.fontLarge -> tvTest.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f)//大
            R.id.colorRed -> tvTest.setTextColor(Color.RED)
            R.id.colorBlack -> tvTest.setTextColor(Color.BLACK)
            R.id.menuToast -> Toast.makeText(this, "你点击了普通菜单项", Toast.LENGTH_SHORT).show()
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }
}