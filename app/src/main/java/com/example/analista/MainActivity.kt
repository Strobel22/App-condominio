package com.example.analista

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.appcondominio.PainelActivity2

class MainActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etSenha: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnCadastrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etEmail = findViewById(R.id.etEmail)
        etSenha = findViewById(R.id.etSenha)
        btnLogin = findViewById(R.id.btnLogin)
        btnCadastrar = findViewById(R.id.btnCadastrar)

        // Botão Login
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val senha = etSenha.text.toString().trim()

            when {
                email.isEmpty() -> etEmail.error = "Informe seu e-mail"
                senha.isEmpty() -> etSenha.error = "Informe sua senha"
                else -> {
                    Toast.makeText(this, "Login realizado!", Toast.LENGTH_SHORT).show()

                    val x = Intent(this, PainelActivity2::class.java)
                    startActivity(x)
                }
            }
        }
    }
}

    // Botão Cadastrar → abre CadastroActivity
    //btnCadastrar.setOnClickListener {
    //  startActivity(Intent(this, Cadastro::class.java))
    //}
