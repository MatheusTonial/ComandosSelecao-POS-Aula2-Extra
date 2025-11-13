package com.tonial.comandosselecao_pos_aula2_extra

import android.content.Intent
import android.os.Bundle
import android.view.View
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
    }

    fun btn1VerificaValorIntervalo(view: View) {
        val intent = Intent(this, Ex1VerificaValorIntervalo::class.java)
        startActivity(intent)
    }

    fun btn2ValidaSenha(view: View) {}

    fun btn11CalculaValorTroco(view: View) {}
    fun btn3ClassificaAltura(view: View) {}

}