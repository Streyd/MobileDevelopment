package com.example.task_4

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class SuccessFragment : Fragment() {

    // интерфейс колбэков, который хост (в нашем случае - код в Compose NavHost) установит перед добавлением фрагмента
    interface Callbacks {
        fun onBack()
        fun onNavigateToLogin()
    }

    // публичное поле для передачи колбэков
    var callbacks: Callbacks? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate простую разметку (ниже — код файла fragment_success.xml)
        return inflater.inflate(R.layout.fragment_success, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val txt = view.findViewById<TextView>(R.id.success_text)
        val btnLogout = view.findViewById<Button>(R.id.btn_logout)
        val btnBack = view.findViewById<Button>(R.id.btn_back)

        txt.text = "Вы успешно вошли"

        btnLogout.setOnClickListener {
            // Навигация на экран логина (Compose NavController будет вызван через колбэк)
            callbacks?.onNavigateToLogin()
        }

        btnBack.setOnClickListener {
            callbacks?.onBack()
        }
    }
}
