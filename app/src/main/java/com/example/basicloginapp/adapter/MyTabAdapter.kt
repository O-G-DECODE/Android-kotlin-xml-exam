package com.example.basicloginapp.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.basicloginapp.Fragments.MondayFragment
import com.example.basicloginapp.Fragments.TuesdayFragment
import com.example.basicloginapp.Fragments.WednesdayFragment

class MyTabAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity){
    override fun getItemCount(): Int = 3
    override fun createFragment(position: Int): Fragment {
        return  when (position){
            0 -> MondayFragment()
            1 -> TuesdayFragment()
            else -> WednesdayFragment()
        }
    }
}