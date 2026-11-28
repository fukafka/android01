package com.norajet.firstgame
import android.widget.Toast
import android.app.Activity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class Animal(val name: String, val img: Int)

class RecyclerActivity : Activity() {
    private lateinit var adapter: AnimalAdapter
    private val animals = mutableListOf(
        Animal("Lion", R.drawable.lion),
        Animal("Monkey", R.drawable.monkey),
        Animal("Cat", R.drawable.cat),
        Animal("Elephant", R.drawable.elephant),
        Animal("Dog", R.drawable.dog),
        Animal("Tiger", R.drawable.tiger),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycler)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = AnimalAdapter(animals) { animal ->
            Toast.makeText(this, animal.name, Toast.LENGTH_SHORT).show()

            animals.add(Animal(animal.name, animal.img))
            adapter.notifyItemInserted(animals.size - 1)
            recyclerView.scrollToPosition(animals.size - 1)
        }

        recyclerView.adapter = adapter
    }
}


class AnimalAdapter(
    private val items: MutableList<Animal>,
    private val onClick: (Animal) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivAnimal: ImageView = view.findViewById(R.id.ivAnimal)
        val tvName: TextView = view.findViewById(R.id.tvName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_animal_rv, parent, false)
        return VH(view)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val animal = items[position]
        holder.tvName.text = animal.name
        holder.ivAnimal.setImageResource(animal.img)

        holder.itemView.setOnClickListener { onClick(animal) }
    }
}