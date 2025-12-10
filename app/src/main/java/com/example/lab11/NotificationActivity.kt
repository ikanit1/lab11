package com.example.lab11

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.core.app.TaskStackBuilder

class NotificationActivity : AppCompatActivity() {
    
    private val CHANNEL_ID = "lab11_channel"
    private val NOTIFY_ID = 1
    private val PERMISSION_REQUEST_CODE = 100
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)
        
        createNotificationChannel()
        requestNotificationPermission()
        
        // Простое уведомление
        val btnSimpleNotification = findViewById<Button>(R.id.btnSimpleNotification)
        btnSimpleNotification?.setOnClickListener {
            showSimpleNotification()
        }
        
        // Уведомление с действием
        val btnNotificationWithAction = findViewById<Button>(R.id.btnNotificationWithAction)
        btnNotificationWithAction?.setOnClickListener {
            showNotificationWithAction()
        }
        
        // Уведомление с кнопками
        val btnNotificationWithButtons = findViewById<Button>(R.id.btnNotificationWithButtons)
        btnNotificationWithButtons?.setOnClickListener {
            showNotificationWithButtons()
        }
        
        // Уведомление с высоким приоритетом
        val btnHighPriorityNotification = findViewById<Button>(R.id.btnHighPriorityNotification)
        btnHighPriorityNotification?.setOnClickListener {
            showHighPriorityNotification()
        }
    }
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = getString(R.string.channel_name)
            val descriptionText = getString(R.string.channel_description)
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                    PERMISSION_REQUEST_CODE
                )
            }
        }
    }
    
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Разрешение на уведомления предоставлено", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Разрешение на уведомления необходимо для работы функции", Toast.LENGTH_LONG).show()
            }
        }
    }
    
    // Простое уведомление
    private fun showSimpleNotification() {
        if (!checkNotificationPermission()) return
        
        val mBuilder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(getString(R.string.notification_title))
            .setContentText(getString(R.string.notification_text))
        
        val mNotificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        mNotificationManager.notify(NOTIFY_ID, mBuilder.build())
    }
    
    private fun checkNotificationPermission(): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                Toast.makeText(this, "Необходимо разрешение на уведомления", Toast.LENGTH_SHORT).show()
                requestNotificationPermission()
                return false
            }
        }
        return true
    }
    
    // Уведомление с действием (открывает MainActivity при нажатии)
    private fun showNotificationWithAction() {
        if (!checkNotificationPermission()) return
        val mBuilder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(getString(R.string.notification_title))
            .setContentText(getString(R.string.notification_text))
        
        val resultIntent = Intent(this, MainActivity::class.java)
        val stackBuilder = TaskStackBuilder.create(this)
        stackBuilder.addParentStack(MainActivity::class.java)
        stackBuilder.addNextIntent(resultIntent)
        val resultPendingIntent = stackBuilder.getPendingIntent(
            0,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        mBuilder.setContentIntent(resultPendingIntent)
        
        // Добавляем звук, вибрацию и свет
        mBuilder.setDefaults(NotificationCompat.DEFAULT_ALL)
        
        val mNotificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        mNotificationManager.notify(NOTIFY_ID, mBuilder.build())
    }
    
    // Уведомление с кнопками действий
    private fun showNotificationWithButtons() {
        if (!checkNotificationPermission()) return
        val checkIntent = Intent(this, MainActivity::class.java)
        val checkPendingIntent = PendingIntent.getActivity(
            this, 0, checkIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val closeIntent = Intent(this, NotificationActivity::class.java)
        val closePendingIntent = PendingIntent.getActivity(
            this, 0, closeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val mBuilder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentIntent(checkPendingIntent)
            .setContentTitle(getString(R.string.notification_title))
            .setContentText(getString(R.string.notification_text))
            .addAction(
                android.R.drawable.ic_menu_view,
                getString(R.string.action_ok),
                checkPendingIntent
            )
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                getString(R.string.action_close),
                closePendingIntent
            )
        
        val mNotificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        mNotificationManager.notify(NOTIFY_ID, mBuilder.build())
    }
    
    // Уведомление с высоким приоритетом (heads-up)
    private fun showHighPriorityNotification() {
        if (!checkNotificationPermission()) return
        val resultIntent = Intent(this, MainActivity::class.java)
        val resultPendingIntent = PendingIntent.getActivity(
            this, 0, resultIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val mBuilder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(getString(R.string.high_priority_title))
            .setContentText(getString(R.string.high_priority_text))
            .setContentIntent(resultPendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setDefaults(NotificationCompat.DEFAULT_VIBRATE)
            .setAutoCancel(true)
        
        val mNotificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        mNotificationManager.notify(NOTIFY_ID, mBuilder.build())
    }
}

