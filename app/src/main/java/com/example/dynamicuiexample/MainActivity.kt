package com.example.dynamicuiexample

import android.os.Bundle
import android.widget.CheckBox
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val animalNameList = listOf("Dog", "Cat", "Bear", "Rabbit")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        // The following code can be used to generate a textView dynamically/programmatically using Kotlin code

        /*
            val tv = TextView(this)
            tv.text = "Hello World change"
            tv.textSize = 30f
            //View.generateViewId() // this generates an id for that view
            findViewById<GridLayout>(R.id.grid_layout).addView(tv)
        */


        // Iterate through each animal in the given list above
        // and dynamically display corresponding views for each of them on the screen
        for (item in animalNameList) {
            createViewElement(item)
        }

    }


    private fun createViewElement(animalName: String){

        // parentView is the parent layout that will eventually hold the inflated layouts (animals)
        val parentView = findViewById<GridLayout>(R.id.grid_layout)

        // This helps us to set in widgets in that view and then put them on the screen
        // the third parameter false value ensures that the view is not attached immediately (does not make it appear yet)
        val animalView = layoutInflater.inflate(R.layout.animal_layout, parentView, false)

        // Find the view by their ids
        val animalImage = animalView.findViewById<ImageView>(R.id.animal_image)
        val animalNameTextView = animalView.findViewById<TextView>(R.id.animal_text)
        val animalLikeCheckBox = animalView.findViewById<CheckBox>(R.id.like_or_not)

        // Set an onClickListener for each checkbox
        // if checked, show a toast message
        animalLikeCheckBox.setOnClickListener {
            if (animalLikeCheckBox.isChecked) {
                Toast.makeText(this, "You like $animalName", Toast.LENGTH_SHORT).show()
            }
        }


        // Based on position, get the corresponding image id
        // This works because the name given to each image is the same as the animal names
        val imageId = resources.getIdentifier(animalName.lowercase(), "drawable", packageName)


        // Set the imageId and text
        animalImage.setImageResource(imageId)
        animalNameTextView.text = animalName

        // DO NOT FORGET to call addView at the end to display the above views on screen
        parentView.addView(animalView)
    }
}