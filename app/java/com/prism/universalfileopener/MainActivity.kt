package com.prism.universalfileopener

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val PICK_FILE = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
        }

        val title = TextView(this).apply {
            text = "Universal Smart File Opener"
            textSize = 25f
        }

        val description = TextView(this).apply {
            text = "Select any file to open it with a compatible app."
            textSize = 16f
        }

        val button = Button(this).apply {
            text = "Choose a File"
            setOnClickListener {
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "*/*"
                }
                startActivityForResult(intent, PICK_FILE)
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(button)

        setContentView(layout)
    }

    @Deprecated("Deprecated Android callback")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_FILE &&
            resultCode == RESULT_OK) {

            val uri: Uri? = data?.data

            if (uri != null) {
                try {
                    val mime = contentResolver.getType(uri) ?: "*/*"

                    val openIntent = Intent(Intent.ACTION_VIEW).apply {
                        setDataAndType(uri, mime)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }

                    startActivity(openIntent)

                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "No compatible app found to open this file.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
