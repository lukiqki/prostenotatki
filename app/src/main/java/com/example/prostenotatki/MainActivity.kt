package com.example.prostenotatki

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val nowezadanietxt = findViewById<EditText>(R.id.nowezadanieedittext)
        val button1 = findViewById<Button>(R.id.button1)
        val lisview1 = findViewById<ListView>(R.id.listview1)

        val listazadan = mutableListOf("Zakupy: chleb, masło, ser","Do zrobienia: obiad, umyć podłogi","weekend: kino, spacer z psem")

        val adapter1 = ArrayAdapter(this, android.R.layout.simple_list_item_1, listazadan)
        lisview1.adapter = adapter1



        button1.setOnClickListener {
            val nowezadaniestr = nowezadanietxt.text.toString()

            if (nowezadaniestr.isNotEmpty()){
                listazadan.add(nowezadaniestr)
                adapter1.notifyDataSetChanged()
                nowezadanietxt.text.clear()
            }
        }

    }
}





