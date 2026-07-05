package com.example.viewdata

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.viewdata.databinding.ActivityListViewBinding
import java.util.Arrays

class ListViewActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var dataArray: Array<String> = resources.getStringArray(R.array.jurusan)
        Arrays.sort(dataArray)
        var adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dataArray)
        binding.listView.adapter = adapter
    }
}