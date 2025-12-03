package com.example.taboolaassignment

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

class XmlMainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_xml_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        CoroutineScope(Dispatchers.IO).launch {
            val items = fetchItems()
            withContext(Dispatchers.Main) {
                recyclerView.adapter = ItemAdapter(items)
            }
        }
    }

    private fun fetchItems(): List<Item?> {
        val url = URL("https://s3-us-west-2.amazonaws.com/taboola-mobile-sdk/public/home_assignment/data.json")
        val json = url.readText()
        val responseItems: List<Item> = Gson().fromJson(json, object : TypeToken<List<Item>>() {}.type)

        val displayItems = MutableList<Item?>(10) { null }
        var sourceIndex = 0
        for (i in 0 until 10) {
            // Leave cells 3 (index 2) and 10 (index 9) empty
            if (i != 2 && i != 9) {
                if (sourceIndex < responseItems.size) {
                    displayItems[i] = responseItems[sourceIndex]
                    sourceIndex++
                }
            }
        }
        return displayItems
    }
}