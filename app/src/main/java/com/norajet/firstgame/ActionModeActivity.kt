package com.norajet.firstgame

import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.ActionMode
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast


data class Row(val text: String, val img: Int)

class ActionModeActivity : Activity() {

    private lateinit var listView: ListView
    private lateinit var adapter: RowAdapter
    private var actionMode: ActionMode? = null

    private val items = mutableListOf(
        Row("One", R.mipmap.ic_launcher),
        Row("Two", R.mipmap.ic_launcher),
        Row("Three", R.mipmap.ic_launcher),
        Row("Four", R.mipmap.ic_launcher),
        Row("Five", R.mipmap.ic_launcher),
    )

    private val selected = mutableSetOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_action_mode)

        listView = findViewById(R.id.listView)
        adapter = RowAdapter(this, items, selected)
        listView.adapter = adapter

        listView.setOnItemLongClickListener { _, _, position, _ ->
            selected.add(position)
            adapter.notifyDataSetChanged()
            if (actionMode == null) {
                actionMode = startActionMode(callback)
            }
            updateTitle()
            true
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            if (actionMode != null) {
                if (!selected.remove(position)) selected.add(position)
                adapter.notifyDataSetChanged()
                updateTitle()
            }
        }
    }

    private fun updateTitle() {
        actionMode?.title = "已选择 ${selected.size} 项"
    }

    private val callback = object : ActionMode.Callback {

        override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
            menuInflater.inflate(R.menu.context_menu, menu)
            return true
        }

        override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean {
            mode.title = "已选择 ${selected.size} 项"
            return true
        }

        override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
            return when (item.itemId) {
                R.id.action_delete -> {
                    selected.sortedDescending().forEach { items.removeAt(it) }
                    selected.clear()
                    adapter.notifyDataSetChanged()
                    Toast.makeText(this@ActionModeActivity, "已删除", Toast.LENGTH_SHORT).show()
                    mode.finish()
                    true
                }
                R.id.action_edit -> {
                    Toast.makeText(this@ActionModeActivity, "编辑 ${selected.size} 项", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }

        override fun onDestroyActionMode(mode: ActionMode) {
            actionMode = null
            selected.clear()
            adapter.notifyDataSetChanged()
        }
    }
}


private class RowAdapter(
    context: Context,
    private val items: MutableList<Row>,
    private val selected: MutableSet<Int>
) : ArrayAdapter<Row>(context, R.layout.item_action_mode, items) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_action_mode, parent, false)

        val row = items[position]
        view.findViewById<TextView>(R.id.tvItem).text = row.text
        view.findViewById<ImageView>(R.id.ivItem).setImageResource(row.img)

        view.setBackgroundColor(
            if (selected.contains(position)) 0xFF33B5E5.toInt() else Color.TRANSPARENT
        )
        val tv = view.findViewById<TextView>(R.id.tvItem)
        tv.setTextColor(if (selected.contains(position)) Color.WHITE else Color.BLACK)

        return view
    }
}