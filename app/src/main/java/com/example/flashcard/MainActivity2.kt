package com.example.flashcard

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.EditText
import android.content.intent
class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        val editTextField=findViewById<EditText>(R.id.editTextField)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<View>(R.id.image1).setOnClickListener {
            finish()
        }
        findViewById<EditText>(R.id.editTextField).text.toString()
    }
    val data = Intent()
    // create a new Intent, this is where we will put our data

    data.putExtra(
    "editTextField"
    "Saisir une question"
    ) // puts one string into the Intent, with the key as 'string1'

    data.putExtra(
   "editTextText2"
    "Saisir une reponse"
    ) // puts another string into the Intent, with the key as 'string2

    setResult(RESULT_OK, data) // set result code and bundle data for response

    finish() // closes this activity and pass data to the original activity that launched this activity
}





