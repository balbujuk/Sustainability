package com.example.bailasan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        enableEdgeToEdge()

        // ربط الـ XML بالـ Activity
        setContentView(R.layout.activity_main)

        // الحصول على المرجع للأزرار
        val learnButton: Button = findViewById(R.id.learn_btn)
        val playerButton: Button = findViewById(R.id.player_btn)

        // تعيين وظيفة النقر لزر التعلم
        learnButton.setOnClickListener {
            // افتراض أن نشاط التعلم يُدعى LearnActivity
            val intent = Intent(this, Learn::class.java)
            startActivity(intent)
        }

        // تعيين وظيفة النقر لزر اللعبة
        playerButton.setOnClickListener {
            try {
                val intent = Intent(this, PlayActivity::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                e.printStackTrace()
                // يمكنك إضافة Toast لعرض رسالة خطأ للمستخدم
            }
        }
    }
}