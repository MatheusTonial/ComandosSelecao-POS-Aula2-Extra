package com.tonial.comandosselecao_pos_aula2_extra

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Ex1VerificaValorIntervalo : AppCompatActivity() {

    private lateinit var etValor: EditText
    private  lateinit var tvResultado: TextView
    private var defaultTextColor: Int = 0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ex1_verifica_valor_intervalo)

        etValor = findViewById(R.id.etEx1)
        tvResultado = findViewById(R.id.tvResultadoEx1)
        defaultTextColor = tvResultado.currentTextColor
    }

    fun VerificarIntervalo(view: View) {
        val valor = etValor.text.toString().toIntOrNull()
        if(valor == null){
            tvResultado.setTextColor(ContextCompat.getColor(this, R.color.red))
            tvResultado.text = "Valor inválido"
        }
        else if(valor >= 5 && valor <= 20){
            tvResultado.setTextColor(ContextCompat.getColor(this, R.color.green))
            tvResultado.text = "Valor dentro do intervalo"
        }
        else{
            tvResultado.setTextColor(defaultTextColor)
            tvResultado.text = "Valor fora do intervalo"
        }

    }
}