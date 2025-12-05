package com.example.app_3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
// Класс FirstFragment представляет собой экран (фрагмент) приложения.
// Он наследуется от базового класса Fragment, что даёт ему возможность
// участвовать в системе фрагментов Android и управлять своей разметкой.

class SecondFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_second, container, false)
    }


}
