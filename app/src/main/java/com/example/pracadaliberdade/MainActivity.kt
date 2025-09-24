package com.example.pracadaliberdade

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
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
        findViewById<Button>(R.id.btnLocalizacao).setOnClickListener {
            startActivity(Intent(this, LocalizacaoActivity::class.java))
        }
        findViewById<Button>(R.id.btnPrato).setOnClickListener {
            startActivity(Intent(this, PratoActivity::class.java))
        }
        findViewById<Button>(R.id.btnBebida).setOnClickListener {
            startActivity(Intent(this, BebidaActivity::class.java))
        }
        findViewById<Button>(R.id.btnExperiencia).setOnClickListener {
            startActivity(Intent(this, ExperienciaActivity::class.java))
        }
        findViewById<Button>(R.id.btnPrefeitura).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:31992102081")
            startActivity(intent)
        }
        findViewById<Button>(R.id.btnSite).setOnClickListener {
            val uri = Uri.parse("https://www.xapuri.com.br")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }
    }
}