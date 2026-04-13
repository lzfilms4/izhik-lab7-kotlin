package com.example.izhik_kotlin_lab7

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.textViewResult)
        val popupButton: Button = findViewById(R.id.buttonShowPopupMenu)

        popupButton.setOnClickListener { view ->
            showPopupMenu(view)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_settings -> {
                resultTextView.text = getString(R.string.message_settings)
                return true
            }

            R.id.action_lang1 -> {
                item.isChecked = true
                resultTextView.text = getString(R.string.message_java)
                return true
            }

            R.id.action_lang2 -> {
                item.isChecked = true
                resultTextView.text = getString(R.string.message_kotlin)
                return true
            }

            R.id.action_lang3 -> {
                item.isChecked = true
                resultTextView.text = getString(R.string.message_python)
                return true
            }
        }

        return super.onOptionsItemSelected(item)
    }

    private fun showPopupMenu(anchorView: View) {
        val popupMenu = PopupMenu(this, anchorView)
        popupMenu.menuInflater.inflate(R.menu.popup_menu, popupMenu.menu)

        popupMenu.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.popup_menu_1 -> {
                    resultTextView.text = getString(R.string.message_popup_1)
                    true
                }

                R.id.popup_menu_2 -> {
                    resultTextView.text = getString(R.string.message_popup_2)
                    true
                }

                R.id.popup_menu_3 -> {
                    resultTextView.text = getString(R.string.message_popup_3)
                    true
                }

                else -> false
            }
        }

        popupMenu.show()
    }
}
