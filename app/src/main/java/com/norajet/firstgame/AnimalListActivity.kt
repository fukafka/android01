package com.norajet.firstgame

import android.Manifest
import android.app.Activity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.core.app.NotificationCompat

class AnimalListActivity : Activity() {

    private val channelId = "animal_list"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_animal_list)

        //发通知要先申请权限，不申请通知会静默失败
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 100)
        }

        val animals = listOf(
            "lion" to R.drawable.lion,
            "monkey" to R.drawable.monkey,
            "cat" to R.drawable.cat,
            "elephant" to R.drawable.elephant,
            "dog" to R.drawable.dog,
            "tiger" to R.drawable.tiger,
        )

        // SimpleAdapter要List<Map<key, value>>
        val data = animals.map { (name, img) ->
            mapOf("name" to name, "img" to img)
        }

        val adapter = SimpleAdapter(
            this,
            data,
            R.layout.item_animal,                    //列表项布局
            arrayOf("name", "img"),                  //从Map取哪两个key
            intArrayOf(R.id.tvName, R.id.ivAnimal)   //分别塞到哪两个控件
        )

        val listView = findViewById<ListView>(R.id.listView)
        listView.adapter = adapter

        //点击,Toast+发通知
        listView.setOnItemClickListener { _, _, position, _ ->
            val name = animals[position].first
            Toast.makeText(this, "$name", Toast.LENGTH_SHORT).show()
            sendNotification(name)
        }
    }

    private fun sendNotification(title: String) {
        val manager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(channelId, "列表选择", NotificationManager.IMPORTANCE_DEFAULT)
            )
        }

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(title)
            .setContentText("$title")
            .setAutoCancel(true)
            .build()

        manager.notify(title.hashCode(), notification)
    }
}