package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var username: EditText
    private lateinit var password: EditText
    private lateinit var loginBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        username = findViewById(R.id.usernameText)
        password = findViewById(R.id.passwordText)
        loginBtn = findViewById(R.id.loginButton)
        username.addTextChangedListener(myTextWatcher)

        username.addTextChangedListener(myTextWatcher)
        loginBtn.isEnabled = false

        loginBtn.setOnClickListener {
            val inputtedUsername = username.text.toString()
            val intent= Intent(this@MainActivity, MainActivity2::class.java)
            intent.putExtra("USERNAME_KEY", inputtedUsername )
            startActivity(intent)
        }

    }
    private val myTextWatcher: TextWatcher = object: TextWatcher{
        override fun afterTextChanged(s: Editable?) {
        }

        override fun beforeTextChanged(
            s: CharSequence?,
            start: Int,
            count: Int,
            after: Int
        ) {
        }

        override fun onTextChanged(
            s: CharSequence?,
            start: Int,
            before: Int,
            count: Int
        ) {
            val inputtedUsername = username.text.toString()
            val inputtedPassword = password.text.toString()

            loginBtn.isEnabled = inputtedUsername.isNotBlank() && inputtedPassword.isNotBlank()

        }
    }
}