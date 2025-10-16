package com.example.login

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Vista : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_vista)

        val editUser = findViewById<EditText>(R.id.teclado_usuario)
        val editPass = findViewById<EditText>(R.id.teclado_pass)
        val botto = findViewById<Button>(R.id.boton)
        val mensaje = findViewById<TextView>(R.id.mensa)




        val user = "Daniel"
        val password ="abc123"
        botto.setOnClickListener {
            val inputUser = editUser.text.toString()
            val inputPass = editPass.text.toString()
            if(user == inputUser && password == inputPass){
                mensaje.text = "Felicidades si eres tu"
            }else{
                mensaje.text ="Fuckin Intruso"
            }
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}