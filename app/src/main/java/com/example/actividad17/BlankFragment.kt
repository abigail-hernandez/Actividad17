package com.example.actividad17

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.actividad17.databinding.FragmentBlankBinding

const val TAG = "fragmentosLog"
class BlankFragment : Fragment() {

    var _binding: FragmentBlankBinding? = null
    val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        Log.i(TAG, "OnCreateView")
        _binding = FragmentBlankBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG, "OnCreate")
    }

    override fun onDetach() {
        super.onDetach()
        Log.i(TAG, "Activity onDetach")
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.i(TAG, "OnAttach")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.i(TAG, "OnDestroyView")
        _binding = null
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "onDestroy")
    }

    override fun onPause() {
        super.onPause()
        Log.i(TAG, "Activity onPause")
    }

    override fun onResume() {
        super.onResume()
        Log.i(TAG, "Activity onResume")
    }
}