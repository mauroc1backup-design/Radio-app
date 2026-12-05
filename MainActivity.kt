package com.example.radio

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {

    // Modifica/aggiungi le tue radio qui (nome, URL dello stream)
    private val stations = listOf(
        "Radio Paradise" to "https://stream.radioparadise.com/aac-128",
        "La mia radio" to "https://INSERISCI-URL-STREAM"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        }
        val list = ListView(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity, android.R.layout.simple_list_item_1, stations.map { it.first }
            )
            setOnItemClickListener { _, _, pos, _ ->
                val (name, url) = stations[pos]
                val i = Intent(this@MainActivity, RadioService::class.java)
                    .putExtra(RadioService.EXTRA_NAME, name)
                    .putExtra(RadioService.EXTRA_URL, url)
                startForegroundService(i)
            }
        }
        val stop = Button(this).apply {
            text = "Stop"
            setOnClickListener {
                startService(
                    Intent(this@MainActivity, RadioService::class.java)
                        .setAction(RadioService.ACTION_STOP)
                )
            }
        }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(stop)
            addView(list)
        })
    }
}
