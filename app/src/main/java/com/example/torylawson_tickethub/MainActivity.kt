package com.example.torylawson_tickethub

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat

// Tory Lawson
// 3.4 Performance Assessment - Concert Ticket Mobile App
// 07/09/2026
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinner = findViewById<Spinner>(R.id.spin_choice)
        val ticketAmount = findViewById<EditText>(R.id.ticket_amount)
        val calculateButton = findViewById<Button>(R.id.btn_calc)
        val result = findViewById<TextView>(R.id.txt_result)

        calculateButton.setOnClickListener {
            val ticketsText = ticketAmount.text.toString()

            if (ticketsText.isEmpty()) {
                Toast.makeText(this, "Please enter the number of tickets.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val numberOfTickets = ticketsText.toInt()
            val selectedEvent = spinner.selectedItem.toString()

            val ticketPrice = when (selectedEvent) {
                "Pop Music Festival" -> 49.99
                "Jazz Music Festival" -> 45.99
                "Country Music Festival" -> 42.99
                else -> 0.0
            }

            val totalCost = numberOfTickets * ticketPrice
            val currency = NumberFormat.getCurrencyInstance().format(totalCost)

            result.text = "Total Cost: $currency"
        }
    }
}