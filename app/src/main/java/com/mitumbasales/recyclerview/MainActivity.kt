package com.mitumbasales.recyclerview
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mitumbasales.recyclerview.R

class MainActivity : AppCompatActivity() {
    private lateinit var rvNames: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvNames = findViewById(R.id.rvnames)

        val names = listOf(
            "Mahado", "Ahme", "Maryam", "Meron", "Hellen", "Semhal",
            "Arsema", "Birhanu", "Helen", "Kevine", "Rigbe", "Yoradanos",
            "Meron", "Hellen", "Semhal", "Arsema", "Birhanu", "Helen",
            "Kevine", "Rigbe", "Yoradanos", "Meron", "Hellen", "Semhal",
            "Arsema", "Birhanu", "Helen", "Kevine", "Rigbe", "Yoradanos",
            "Meron", "Hellen", "Semhal", "Arsema", "Birhanu", "Helen"
        )

        val namesAdapter = NamesRvAdapter(names)
        rvNames.layoutManager = GridLayoutManager(this, 3)
        rvNames.adapter = namesAdapter
    }
}