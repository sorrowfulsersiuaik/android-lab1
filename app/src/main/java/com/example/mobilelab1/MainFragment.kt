package com.example.mobilelab1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class BlankFragment : Fragment(R.layout.fragment_main) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etName = view.findViewById<EditText>(R.id.etName)
        val etSurname = view.findViewById<EditText>(R.id.etSurname)
        val btnShow = view.findViewById<Button>(R.id.btnShow)
        val tvResult = view.findViewById<TextView>(R.id.tvResult)

        btnShow.setOnClickListener {
            val result = "${etName.text} ${etSurname.text}"
            tvResult.text = result
        }
    }
}