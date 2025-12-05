package com.bignerdranch.android.zd3_1_siver

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText

class SignInActivity : Activity() {

    private lateinit var email: EditText
    private lateinit var password: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)

        email = findViewById(R.id.email)
        password = findViewById(R.id.password)
    }

    fun login(view: View) {
        val emailText = email.text.toString()
        val passwordText = password.text.toString()

        if (emailText.isNotEmpty() && passwordText.isNotEmpty()) {
            val intent = Intent(this, QuestsActivity::class.java)
            startActivity(intent)
        } else {
            AlertDialog.Builder(this)
                .setTitle("Error")
                .setMessage("У вас есть пустые поля")
                .setPositiveButton("Ok", null)
                .create()
                .show()
        }
    }
}