package dev.rafid.daftar_tugas_m.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import dev.rafid.daftar_tugas_m.R

class chat_fragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_chat_fragment, container, false)
        val textViewName = view.findViewById<TextView>(R.id.TextViewNama)
        textViewName.text = "Budi"
        return view
    }
}